package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0014J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\t\u0010,\u001a\u00020\u000bH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u0007H\u00c6\u0003J\t\u00100\u001a\u00020\u0012H\u00c6\u0003J~\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u00020\u000bH\u00d6\u0001J\t\u00106\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&\u00a8\u00067"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotUiState;", "", "status", "Lar/edu/dai/robotmonitor/ui/FleetStatus;", "refreshing", "", "errorWithStoredData", "", "lastSuccessAt", "", "totalRobots", "", "visibleRobots", "", "Lar/edu/dai/robotmonitor/ui/RobotItemUi;", "criticalOnly", "search", "operator", "Lar/edu/dai/robotmonitor/ui/OperatorUi;", "notice", "(Lar/edu/dai/robotmonitor/ui/FleetStatus;ZLjava/lang/String;Ljava/lang/Long;ILjava/util/List;ZLjava/lang/String;Lar/edu/dai/robotmonitor/ui/OperatorUi;Ljava/lang/String;)V", "getCriticalOnly", "()Z", "getErrorWithStoredData", "()Ljava/lang/String;", "getLastSuccessAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNotice", "getOperator", "()Lar/edu/dai/robotmonitor/ui/OperatorUi;", "getRefreshing", "getSearch", "getStatus", "()Lar/edu/dai/robotmonitor/ui/FleetStatus;", "getTotalRobots", "()I", "getVisibleRobots", "()Ljava/util/List;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lar/edu/dai/robotmonitor/ui/FleetStatus;ZLjava/lang/String;Ljava/lang/Long;ILjava/util/List;ZLjava/lang/String;Lar/edu/dai/robotmonitor/ui/OperatorUi;Ljava/lang/String;)Lar/edu/dai/robotmonitor/ui/RobotUiState;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class RobotUiState {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.ui.FleetStatus status = null;
    private final boolean refreshing = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorWithStoredData = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastSuccessAt = null;
    private final int totalRobots = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> visibleRobots = null;
    private final boolean criticalOnly = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String search = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.ui.OperatorUi operator = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String notice = null;
    
    public RobotUiState(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetStatus status, boolean refreshing, @org.jetbrains.annotations.Nullable()
    java.lang.String errorWithStoredData, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSuccessAt, int totalRobots, @org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> visibleRobots, boolean criticalOnly, @org.jetbrains.annotations.NotNull()
    java.lang.String search, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.OperatorUi operator, @org.jetbrains.annotations.Nullable()
    java.lang.String notice) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.FleetStatus getStatus() {
        return null;
    }
    
    public final boolean getRefreshing() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorWithStoredData() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastSuccessAt() {
        return null;
    }
    
    public final int getTotalRobots() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> getVisibleRobots() {
        return null;
    }
    
    public final boolean getCriticalOnly() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSearch() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.OperatorUi getOperator() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getNotice() {
        return null;
    }
    
    public RobotUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.FleetStatus component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> component6() {
        return null;
    }
    
    public final boolean component7() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.OperatorUi component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.RobotUiState copy(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetStatus status, boolean refreshing, @org.jetbrains.annotations.Nullable()
    java.lang.String errorWithStoredData, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSuccessAt, int totalRobots, @org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> visibleRobots, boolean criticalOnly, @org.jetbrains.annotations.NotNull()
    java.lang.String search, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.OperatorUi operator, @org.jetbrains.annotations.Nullable()
    java.lang.String notice) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}