package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class s4c {
    public static final s4c q;
    public static final s4c t;
    public static final s4c u;
    public static final /* synthetic */ s4c[] v;

    static {
        s4c s4cVar = new s4c("LIST", 0);
        q = s4cVar;
        s4c s4cVar2 = new s4c("GRID", 1);
        t = s4cVar2;
        s4c s4cVar3 = new s4c("GRID_TITLES", 2);
        u = s4cVar3;
        v = new s4c[]{s4cVar, s4cVar2, s4cVar3};
    }

    public static s4c valueOf(String str) {
        return (s4c) Enum.valueOf(s4c.class, str);
    }

    public static s4c[] values() {
        return (s4c[]) v.clone();
    }
}
