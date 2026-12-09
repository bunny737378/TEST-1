package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ea7 {
    public static final mu5 a = new mu5("COMPLETING_ALREADY", (byte) 2);
    public static final mu5 b = new mu5("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final mu5 c = new mu5("COMPLETING_RETRY", (byte) 2);
    public static final mu5 d = new mu5("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final mu5 e = new mu5("SEALED", (byte) 2);
    public static final cp4 f = new cp4(false);
    public static final cp4 g = new cp4(true);

    public static final Object a(Object obj) {
        uy6 uy6Var = obj instanceof uy6 ? (uy6) obj : null;
        return uy6Var != null ? uy6Var.a : obj;
    }
}
