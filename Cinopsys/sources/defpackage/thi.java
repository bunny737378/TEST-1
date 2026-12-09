package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class thi {
    public static final thi q;
    public static final thi t;
    public static final thi u;
    public static final /* synthetic */ thi[] v;

    static {
        thi thiVar = new thi("ContinueTraversal", 0);
        q = thiVar;
        thi thiVar2 = new thi("SkipSubtreeAndContinueTraversal", 1);
        t = thiVar2;
        thi thiVar3 = new thi("CancelTraversal", 2);
        u = thiVar3;
        v = new thi[]{thiVar, thiVar2, thiVar3};
    }

    public static thi valueOf(String str) {
        return (thi) Enum.valueOf(thi.class, str);
    }

    public static thi[] values() {
        return (thi[]) v.clone();
    }
}
