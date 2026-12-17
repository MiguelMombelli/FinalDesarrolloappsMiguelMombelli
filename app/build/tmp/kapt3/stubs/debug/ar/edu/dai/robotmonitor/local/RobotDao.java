package ar.edu.dai.robotmonitor.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0010H\'J\u0010\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010H\'J$\u0010\u0013\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0014\u001a\u00020\u0012H\u0097@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016"}, d2 = {"Lar/edu/dai/robotmonitor/local/RobotDao;", "", "()V", "eliminarTodos", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guardarSincronizacion", "info", "Lar/edu/dai/robotmonitor/local/SyncInfoEntity;", "(Lar/edu/dai/robotmonitor/local/SyncInfoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarTodos", "robots", "", "Lar/edu/dai/robotmonitor/local/RobotEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observarTodos", "Lkotlinx/coroutines/flow/Flow;", "observarUltimaSincronizacion", "", "reemplazarFlota", "sincronizadoEn", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract class RobotDao {
    
    public RobotDao() {
        super();
    }
    
    @androidx.room.Query(value = "SELECT * FROM robots ORDER BY id")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity>> observarTodos();
    
    @androidx.room.Query(value = "DELETE FROM robots")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminarTodos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 3)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarTodos(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity> robots, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT lastSuccessAt FROM sync_info WHERE id = 0")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Long> observarUltimaSincronizacion();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object guardarSincronizacion(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.SyncInfoEntity info, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object reemplazarFlota(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.local.RobotEntity> robots, long sincronizadoEn, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}