package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uwj extends fu5 implements ut5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwj(ixj ixjVar, byte b) {
        super(2, ixjVar, ixj.class, "confirmRatings", "confirmRatings(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = b;
        switch (b) {
            case 1:
                super(2, ixjVar, ixj.class, "confirmFavourites", "confirmFavourites(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 2:
                super(2, ixjVar, ixj.class, "confirmWatchlist", "confirmWatchlist(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                Object objF = ((ixj) obj3).f((List) obj, (ja3) obj2);
                return objF == jc3Var ? objF : woiVar;
            case 1:
                Object objD = ((ixj) obj3).d((List) obj, (ja3) obj2);
                return objD == jc3Var ? objD : woiVar;
            case 2:
                Object objG = ((ixj) obj3).g((List) obj, (ja3) obj2);
                return objG == jc3Var ? objG : woiVar;
            default:
                return ((mfk) obj3).f((String) obj, (ja3) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uwj(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(i, obj, cls, str, str2, i2);
        this.z = (byte) 3;
    }
}
