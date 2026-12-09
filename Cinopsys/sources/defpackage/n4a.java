package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class n4a {
    public static final n4a q;
    public static final n4a t;
    public static final n4a u;
    public static final n4a v;
    public static final n4a w;
    public static final /* synthetic */ n4a[] x;

    static {
        n4a n4aVar = new n4a("Idle", 0);
        q = n4aVar;
        n4a n4aVar2 = new n4a("MutatingPendingCatchUp", 1);
        t = n4aVar2;
        n4a n4aVar3 = new n4a("MutatingCatchingUp", 2);
        u = n4aVar3;
        n4a n4aVar4 = new n4a("Mutating", 3);
        v = n4aVar4;
        n4a n4aVar5 = new n4a("Handoff", 4);
        w = n4aVar5;
        x = new n4a[]{n4aVar, n4aVar2, n4aVar3, n4aVar4, n4aVar5};
    }

    public static n4a valueOf(String str) {
        return (n4a) Enum.valueOf(n4a.class, str);
    }

    public static n4a[] values() {
        return (n4a[]) x.clone();
    }
}
