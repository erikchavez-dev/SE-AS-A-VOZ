package com.lorotradepirata.app.ml;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/lorotradepirata/app/ml/OnnxInferenceHelper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "env", "Lai/onnxruntime/OrtEnvironment;", "session", "Lai/onnxruntime/OrtSession;", "close", "", "predict", "", "keypoints", "", "app_debug"})
public final class OnnxInferenceHelper {
    @org.jetbrains.annotations.NotNull()
    private final ai.onnxruntime.OrtEnvironment env = null;
    @org.jetbrains.annotations.Nullable()
    private ai.onnxruntime.OrtSession session;
    
    public OnnxInferenceHelper(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    /**
     * Returns predicted label index or -1 if model not loaded
     */
    public final int predict(@org.jetbrains.annotations.NotNull()
    float[] keypoints) {
        return 0;
    }
    
    public final void close() {
    }
}