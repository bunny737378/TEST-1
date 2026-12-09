package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z8h {
    public static final z8h q;
    public static final z8h t;
    public static final z8h u;
    public static final /* synthetic */ z8h[] v;

    static {
        z8h z8hVar = new z8h("EARNED", 0);
        q = z8hVar;
        z8h z8hVar2 = new z8h("LOCKED", 1);
        t = z8hVar2;
        z8h z8hVar3 = new z8h("HIDDEN", 2);
        u = z8hVar3;
        v = new z8h[]{z8hVar, z8hVar2, z8hVar3};
    }

    public static z8h valueOf(String str) {
        return (z8h) Enum.valueOf(z8h.class, str);
    }

    public static z8h[] values() {
        return (z8h[]) v.clone();
    }
}
