package com.lorotradepirata.app.ui.history;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eR\u001c\u0010\u0003\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/lorotradepirata/app/ui/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_history", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/lorotradepirata/app/data/TranslationEntity;", "db", "Lcom/lorotradepirata/app/data/AppDatabase;", "clearAll", "", "historyState", "init", "context", "Landroid/content/Context;", "app_debug"})
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.Nullable()
    private com.lorotradepirata.app.data.AppDatabase db;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.flow.StateFlow<? extends java.util.List<com.lorotradepirata.app.data.TranslationEntity>> _history;
    
    public HistoryViewModel() {
        super();
    }
    
    public final void init(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    @androidx.compose.runtime.Composable()
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.lorotradepirata.app.data.TranslationEntity> historyState() {
        return null;
    }
    
    public final void clearAll() {
    }
}