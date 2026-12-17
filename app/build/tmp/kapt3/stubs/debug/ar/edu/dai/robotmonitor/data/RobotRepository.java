package ar.edu.dai.robotmonitor.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001a"}, d2 = {"Lar/edu/dai/robotmonitor/data/RobotRepository;", "", "client", "Lar/edu/dai/robotmonitor/remote/ApiClient;", "dao", "Lar/edu/dai/robotmonitor/local/RobotDao;", "now", "Lkotlin/Function0;", "", "(Lar/edu/dai/robotmonitor/remote/ApiClient;Lar/edu/dai/robotmonitor/local/RobotDao;Lkotlin/jvm/functions/Function0;)V", "fleet", "Lkotlinx/coroutines/flow/Flow;", "Lar/edu/dai/robotmonitor/data/FleetSnapshot;", "getFleet", "()Lkotlinx/coroutines/flow/Flow;", "actualizarFlota", "Lkotlin/Result;", "", "actualizarFlota-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consultarOperador", "", "solicitarOperacion", "Lar/edu/dai/robotmonitor/data/OperationOutcome;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class RobotRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.ApiClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<java.lang.Long> now = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<ar.edu.dai.robotmonitor.data.FleetSnapshot> fleet = null;
    
    public RobotRepository(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.remote.ApiClient client, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDao dao, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Long> now) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<ar.edu.dai.robotmonitor.data.FleetSnapshot> getFleet() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object solicitarOperacion(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperationOutcome> $completion) {
        return null;
    }
    
    /**
     * Las excepciones se propagan; las maneja el ViewModel.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object consultarOperador(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
}