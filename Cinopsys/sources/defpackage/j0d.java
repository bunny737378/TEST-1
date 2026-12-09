package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j0d {
    public static final j0d q;
    public static final j0d t;
    public static final j0d u;
    public static final j0d v;
    public static final j0d w;
    public static final j0d x;
    public static final /* synthetic */ j0d[] y;

    static {
        j0d j0dVar = new j0d("ShutDown", 0);
        q = j0dVar;
        j0d j0dVar2 = new j0d("ShuttingDown", 1);
        t = j0dVar2;
        j0d j0dVar3 = new j0d("Inactive", 2);
        u = j0dVar3;
        j0d j0dVar4 = new j0d("InactivePendingWork", 3);
        v = j0dVar4;
        j0d j0dVar5 = new j0d("Idle", 4);
        w = j0dVar5;
        j0d j0dVar6 = new j0d("PendingWork", 5);
        x = j0dVar6;
        y = new j0d[]{j0dVar, j0dVar2, j0dVar3, j0dVar4, j0dVar5, j0dVar6};
    }

    public static j0d valueOf(String str) {
        return (j0d) Enum.valueOf(j0d.class, str);
    }

    public static j0d[] values() {
        return (j0d[]) y.clone();
    }
}
