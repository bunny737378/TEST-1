package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class m9c {
    public static final m9c A;
    public static final m9c B;
    public static final /* synthetic */ m9c[] C;
    public static final /* synthetic */ ws4 D;
    public static final m9c q;
    public static final m9c t;
    public static final m9c u;
    public static final m9c v;
    public static final m9c w;
    public static final m9c x;
    public static final m9c y;
    public static final m9c z;

    static {
        m9c m9cVar = new m9c("TITLE", 0);
        q = m9cVar;
        m9c m9cVar2 = new m9c("TOP_RATED", 1);
        t = m9cVar2;
        m9c m9cVar3 = new m9c("MY_RATING", 2);
        u = m9cVar3;
        m9c m9cVar4 = new m9c("MOST_RECENT", 3);
        v = m9cVar4;
        m9c m9cVar5 = new m9c("LAST_WATCHED", 4);
        w = m9cVar5;
        m9c m9cVar6 = new m9c("RECENTLY_ADDED", 5);
        x = m9cVar6;
        m9c m9cVar7 = new m9c("RUNTIME", 6);
        y = m9cVar7;
        m9c m9cVar8 = new m9c("EPISODES_LEFT", 7);
        z = m9cVar8;
        m9c m9cVar9 = new m9c("PLAY_COUNT", 8);
        A = m9cVar9;
        m9c m9cVar10 = new m9c("RANDOM", 9);
        B = m9cVar10;
        m9c[] m9cVarArr = {m9cVar, m9cVar2, m9cVar3, m9cVar4, m9cVar5, m9cVar6, m9cVar7, m9cVar8, m9cVar9, m9cVar10};
        C = m9cVarArr;
        D = new ws4(m9cVarArr);
    }

    public static m9c valueOf(String str) {
        return (m9c) Enum.valueOf(m9c.class, str);
    }

    public static m9c[] values() {
        return (m9c[]) C.clone();
    }
}
