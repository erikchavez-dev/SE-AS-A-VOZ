package com.lorotradepirata.app.ml

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import android.content.Context
import java.io.File
import java.io.FileOutputStream
import java.nio.FloatBuffer

class OnnxInferenceHelper(context: Context) {

    private val env: OrtEnvironment = OrtEnvironment.getEnvironment()
    private var session: OrtSession? = null

    init {
        try {
            val modelFile = File(context.filesDir, "sign_model.onnx")
            if (!modelFile.exists()) {
                try {
                    context.assets.open("sign_model.onnx").use { input ->
                        FileOutputStream(modelFile).use { output -> input.copyTo(output) }
                    }
                } catch (_: Exception) { /* model not yet available */ }
            }
            if (modelFile.exists()) {
                session = env.createSession(modelFile.absolutePath)
            }
        } catch (e: Exception) { e.printStackTrace() }
    }

    /** Returns predicted label index or -1 if model not loaded */
    fun predict(keypoints: FloatArray): Int {
        val sess = session ?: return -1
        return try {
            val inputName = sess.inputNames.iterator().next()
            val shape = longArrayOf(1, keypoints.size.toLong())
            val tensor = OnnxTensor.createTensor(
                env,
                FloatBuffer.wrap(keypoints),
                shape
            )
            val result = sess.run(mapOf(inputName to tensor))
            val scores = (result[0].value as Array<*>)[0] as FloatArray
            scores.indices.maxByOrNull { scores[it] } ?: -1
        } catch (e: Exception) { e.printStackTrace(); -1 }
    }

    fun close() { session?.close(); env.close() }
}
