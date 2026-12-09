package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class mqe {
    public static final mqe q;
    public static final mqe t;
    public static final mqe u;
    public static final /* synthetic */ mqe[] v;

    static {
        mqe mqeVar = new mqe("START", 0);
        q = mqeVar;
        mqe mqeVar2 = new mqe("STOP", 1);
        t = mqeVar2;
        mqe mqeVar3 = new mqe("STOP_AND_RESET_REPLAY_CACHE", 2);
        u = mqeVar3;
        v = new mqe[]{mqeVar, mqeVar2, mqeVar3};
    }

    public static mqe valueOf(String str) {
        return (mqe) Enum.valueOf(mqe.class, str);
    }

    public static mqe[] values() {
        return (mqe[]) v.clone();
    }
}
