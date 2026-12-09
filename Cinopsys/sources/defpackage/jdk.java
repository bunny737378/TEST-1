package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class jdk {
    public static final jdk q;
    public static final jdk t;
    public static final jdk u;
    public static final jdk v;
    public static final /* synthetic */ jdk[] w;

    static {
        jdk jdkVar = new jdk("COMPLETE", 0);
        q = jdkVar;
        jdk jdkVar2 = new jdk("RETRY", 1);
        t = jdkVar2;
        jdk jdkVar3 = new jdk("RECORD_FAILURE", 2);
        u = jdkVar3;
        jdk jdkVar4 = new jdk("RECORD_FAILURE_AND_CATCH_UP", 3);
        v = jdkVar4;
        w = new jdk[]{jdkVar, jdkVar2, jdkVar3, jdkVar4};
    }

    public static jdk valueOf(String str) {
        return (jdk) Enum.valueOf(jdk.class, str);
    }

    public static jdk[] values() {
        return (jdk[]) w.clone();
    }
}
