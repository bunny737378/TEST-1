package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class myi {
    public static final myi q;
    public static final myi t;
    public static final myi u;
    public static final myi v;
    public static final myi w;
    public static final myi x;
    public static final /* synthetic */ myi[] y;

    static {
        myi myiVar = new myi("TRAILER", 0);
        q = myiVar;
        myi myiVar2 = new myi("CLIP", 1);
        t = myiVar2;
        myi myiVar3 = new myi("FEATURETTE", 2);
        u = myiVar3;
        myi myiVar4 = new myi("TEASER", 3);
        v = myiVar4;
        myi myiVar5 = new myi("BEHIND_THE_SCENES", 4);
        w = myiVar5;
        myi myiVar6 = new myi("OTHER", 5);
        x = myiVar6;
        y = new myi[]{myiVar, myiVar2, myiVar3, myiVar4, myiVar5, myiVar6};
    }

    public static myi valueOf(String str) {
        return (myi) Enum.valueOf(myi.class, str);
    }

    public static myi[] values() {
        return (myi[]) y.clone();
    }
}
