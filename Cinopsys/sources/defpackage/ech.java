package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ech {
    public static final ech q;
    public static final ech t;
    public static final ech u;
    public static final ech v;
    public static final ech w;
    public static final ech x;
    public static final ech y;
    public static final /* synthetic */ ech[] z;

    static {
        ech echVar = new ech("PROGRESS", 0);
        q = echVar;
        ech echVar2 = new ech("PROFILE", 1);
        t = echVar2;
        ech echVar3 = new ech("SHOW_DETAIL", 2);
        u = echVar3;
        ech echVar4 = new ech("SEASON_DETAIL", 3);
        v = echVar4;
        ech echVar5 = new ech("COMMENTS", 4);
        w = echVar5;
        ech echVar6 = new ech("LIST_DETAIL", 5);
        x = echVar6;
        ech echVar7 = new ech("SYNC_BACKUP", 6);
        y = echVar7;
        z = new ech[]{echVar, echVar2, echVar3, echVar4, echVar5, echVar6, echVar7};
    }

    public static ech valueOf(String str) {
        return (ech) Enum.valueOf(ech.class, str);
    }

    public static ech[] values() {
        return (ech[]) z.clone();
    }
}
