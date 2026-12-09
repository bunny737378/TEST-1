package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class dqd {
    public static final dqd q;
    public static final /* synthetic */ dqd[] t;

    static {
        dqd dqdVar = new dqd("SWAP", 0);
        q = dqdVar;
        t = new dqd[]{dqdVar, new dqd("INSERT", 1)};
    }

    public static dqd valueOf(String str) {
        return (dqd) Enum.valueOf(dqd.class, str);
    }

    public static dqd[] values() {
        return (dqd[]) t.clone();
    }
}
