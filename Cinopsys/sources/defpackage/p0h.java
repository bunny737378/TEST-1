package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class p0h {
    public static final p0h q;
    public static final p0h t;
    public static final p0h u;
    public static final /* synthetic */ p0h[] v;

    static {
        p0h p0hVar = new p0h("Insert", 0);
        q = p0hVar;
        p0h p0hVar2 = new p0h("Delete", 1);
        t = p0hVar2;
        p0h p0hVar3 = new p0h("Replace", 2);
        u = p0hVar3;
        v = new p0h[]{p0hVar, p0hVar2, p0hVar3};
    }

    public static p0h valueOf(String str) {
        return (p0h) Enum.valueOf(p0h.class, str);
    }

    public static p0h[] values() {
        return (p0h[]) v.clone();
    }
}
