package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class jca {
    public static final jca q;
    public static final jca t;
    public static final /* synthetic */ jca[] u;

    static {
        jca jcaVar = new jca("Min", 0);
        q = jcaVar;
        jca jcaVar2 = new jca("Max", 1);
        t = jcaVar2;
        u = new jca[]{jcaVar, jcaVar2};
    }

    public static jca valueOf(String str) {
        return (jca) Enum.valueOf(jca.class, str);
    }

    public static jca[] values() {
        return (jca[]) u.clone();
    }
}
