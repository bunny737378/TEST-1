package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class dsa {
    public static final dsa q;
    public static final dsa t;
    public static final /* synthetic */ dsa[] u;

    static {
        dsa dsaVar = new dsa("Vertical", 0);
        q = dsaVar;
        dsa dsaVar2 = new dsa("Horizontal", 1);
        t = dsaVar2;
        u = new dsa[]{dsaVar, dsaVar2};
    }

    public static dsa valueOf(String str) {
        return (dsa) Enum.valueOf(dsa.class, str);
    }

    public static dsa[] values() {
        return (dsa[]) u.clone();
    }
}
