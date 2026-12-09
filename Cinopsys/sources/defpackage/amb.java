package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class amb {
    public static final amb q;
    public static final amb t;
    public static final amb u;
    public static final amb v;
    public static final amb w;
    public static final /* synthetic */ amb[] x;

    static {
        amb ambVar = new amb("None", 0);
        q = ambVar;
        amb ambVar2 = new amb("Ambiguous", 1);
        t = ambVar2;
        amb ambVar3 = new amb("DeepPress", 2);
        u = ambVar3;
        amb ambVar4 = new amb("Pinch", 3);
        v = ambVar4;
        amb ambVar5 = new amb("Pan", 4);
        w = ambVar5;
        x = new amb[]{ambVar, ambVar2, ambVar3, ambVar4, ambVar5};
    }

    public static amb valueOf(String str) {
        return (amb) Enum.valueOf(amb.class, str);
    }

    public static amb[] values() {
        return (amb[]) x.clone();
    }
}
