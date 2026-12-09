package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class rxi {
    public static final rxi q;
    public static final rxi t;
    public static final /* synthetic */ rxi[] u;

    static {
        rxi rxiVar = new rxi("Lsq2", 0);
        q = rxiVar;
        rxi rxiVar2 = new rxi("Impulse", 1);
        t = rxiVar2;
        u = new rxi[]{rxiVar, rxiVar2};
    }

    public static rxi valueOf(String str) {
        return (rxi) Enum.valueOf(rxi.class, str);
    }

    public static rxi[] values() {
        return (rxi[]) u.clone();
    }
}
