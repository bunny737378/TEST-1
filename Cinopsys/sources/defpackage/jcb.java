package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class jcb {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ jcb[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final hcb Companion;
    public static final jcb INTRO;
    public static final jcb NORMAL;
    public static final jcb PREPAID;
    public static final jcb TRIAL;

    static {
        jcb jcbVar = new jcb("NORMAL", 0);
        NORMAL = jcbVar;
        jcb jcbVar2 = new jcb("INTRO", 1);
        INTRO = jcbVar2;
        jcb jcbVar3 = new jcb("TRIAL", 2);
        TRIAL = jcbVar3;
        jcb jcbVar4 = new jcb("PREPAID", 3);
        PREPAID = jcbVar4;
        jcb[] jcbVarArr = {jcbVar, jcbVar2, jcbVar3, jcbVar4};
        $VALUES = jcbVarArr;
        $ENTRIES = new ws4(jcbVarArr);
        Companion = new hcb();
        $cachedSerializer$delegate = e77.H(ip7.t, new gq9((byte) 29));
    }

    public static jcb valueOf(String str) {
        return (jcb) Enum.valueOf(jcb.class, str);
    }

    public static jcb[] values() {
        return (jcb[]) $VALUES.clone();
    }
}
