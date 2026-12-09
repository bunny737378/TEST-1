package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l5h {
    public static final l5h q;
    public static final l5h t;
    public static final l5h u;
    public static final /* synthetic */ l5h[] v;

    static {
        l5h l5hVar = new l5h("BOLD", 0);
        q = l5hVar;
        l5h l5hVar2 = new l5h("ITALIC", 1);
        t = l5hVar2;
        l5h l5hVar3 = new l5h("LINK", 2);
        u = l5hVar3;
        v = new l5h[]{l5hVar, l5hVar2, l5hVar3};
    }

    public static l5h valueOf(String str) {
        return (l5h) Enum.valueOf(l5h.class, str);
    }

    public static l5h[] values() {
        return (l5h[]) v.clone();
    }
}
