package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class u3c {
    public static final u3c q;
    public static final u3c t;
    public static final u3c u;
    public static final u3c v;
    public static final /* synthetic */ u3c[] w;

    static {
        u3c u3cVar = new u3c("MOVIE_RELEASED", 0);
        q = u3cVar;
        u3c u3cVar2 = new u3c("SHOW_ON_HOLD", 1);
        t = u3cVar2;
        u3c u3cVar3 = new u3c("ANIME_ON_HOLD", 2);
        u = u3cVar3;
        u3c u3cVar4 = new u3c("SHOW_AIRED", 3);
        v = u3cVar4;
        w = new u3c[]{u3cVar, u3cVar2, u3cVar3, u3cVar4};
    }

    public static u3c valueOf(String str) {
        return (u3c) Enum.valueOf(u3c.class, str);
    }

    public static u3c[] values() {
        return (u3c[]) w.clone();
    }
}
