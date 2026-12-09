package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z9h {
    public static final z9h q;
    public static final z9h t;
    public static final z9h u;
    public static final /* synthetic */ z9h[] v;
    public static final /* synthetic */ ws4 w;

    static {
        z9h z9hVar = new z9h("ALL_TIME", 0);
        q = z9hVar;
        z9h z9hVar2 = new z9h("MONTHLY", 1);
        t = z9hVar2;
        z9h z9hVar3 = new z9h("YEARLY", 2);
        u = z9hVar3;
        z9h[] z9hVarArr = {z9hVar, z9hVar2, z9hVar3};
        v = z9hVarArr;
        w = new ws4(z9hVarArr);
    }

    public static z9h valueOf(String str) {
        return (z9h) Enum.valueOf(z9h.class, str);
    }

    public static z9h[] values() {
        return (z9h[]) v.clone();
    }
}
