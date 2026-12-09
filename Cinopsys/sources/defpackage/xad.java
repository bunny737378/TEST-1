package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class xad {
    public static final xad q;
    public static final xad t;
    public static final /* synthetic */ xad[] u;

    static {
        xad xadVar = new xad("Ltr", 0);
        q = xadVar;
        xad xadVar2 = new xad("Rtl", 1);
        t = xadVar2;
        u = new xad[]{xadVar, xadVar2};
    }

    public static xad valueOf(String str) {
        return (xad) Enum.valueOf(xad.class, str);
    }

    public static xad[] values() {
        return (xad[]) u.clone();
    }
}
