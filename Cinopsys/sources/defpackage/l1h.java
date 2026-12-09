package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l1h {
    public static final l1h q;
    public static final l1h t;
    public static final /* synthetic */ l1h[] u;

    static {
        l1h l1hVar = new l1h("MergeIfPossible", 0);
        q = l1hVar;
        l1h l1hVar2 = new l1h("ClearHistory", 1);
        l1h l1hVar3 = new l1h("NeverMerge", 2);
        t = l1hVar3;
        u = new l1h[]{l1hVar, l1hVar2, l1hVar3};
    }

    public static l1h valueOf(String str) {
        return (l1h) Enum.valueOf(l1h.class, str);
    }

    public static l1h[] values() {
        return (l1h[]) u.clone();
    }
}
