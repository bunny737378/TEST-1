package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class yqe {
    public static final yqe q;
    public static final yqe t;
    public static final yqe u;
    public static final /* synthetic */ yqe[] v;

    static {
        yqe yqeVar = new yqe("Hidden", 0);
        q = yqeVar;
        yqe yqeVar2 = new yqe("Expanded", 1);
        t = yqeVar2;
        yqe yqeVar3 = new yqe("PartiallyExpanded", 2);
        u = yqeVar3;
        v = new yqe[]{yqeVar, yqeVar2, yqeVar3};
    }

    public static yqe valueOf(String str) {
        return (yqe) Enum.valueOf(yqe.class, str);
    }

    public static yqe[] values() {
        return (yqe[]) v.clone();
    }
}
