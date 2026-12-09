package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c6h {
    public static final c6h q;
    public static final c6h t;
    public static final c6h u;
    public static final /* synthetic */ c6h[] v;

    static {
        c6h c6hVar = new c6h("None", 0);
        q = c6hVar;
        c6h c6hVar2 = new c6h("Cursor", 1);
        t = c6hVar2;
        c6h c6hVar3 = new c6h("Selection", 2);
        u = c6hVar3;
        v = new c6h[]{c6hVar, c6hVar2, c6hVar3};
    }

    public static c6h valueOf(String str) {
        return (c6h) Enum.valueOf(c6h.class, str);
    }

    public static c6h[] values() {
        return (c6h[]) v.clone();
    }
}
