package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class iib {
    public static final iib q;
    public static final iib t;
    public static final /* synthetic */ iib[] u;

    static {
        iib iibVar = new iib("UNCHANGED", 0);
        q = iibVar;
        iib iibVar2 = new iib("TRANSLUCENT", 1);
        iib iibVar3 = new iib("OPAQUE", 2);
        t = iibVar3;
        u = new iib[]{iibVar, iibVar2, iibVar3};
    }

    public static iib valueOf(String str) {
        return (iib) Enum.valueOf(iib.class, str);
    }

    public static iib[] values() {
        return (iib[]) u.clone();
    }
}
