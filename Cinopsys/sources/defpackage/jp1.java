package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jp1 extends fu5 implements vt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp1(Object obj, byte b) {
        super(3, obj, n2k.class, "removeTracking", "removeTracking(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = b;
        switch (b) {
            case 3:
                super(3, obj, n2k.class, "writeTracking", "writeTracking(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 4:
                super(3, obj, n2k.class, "removeTracking", "removeTracking(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 5:
                super(3, obj, n2k.class, "writeRatings", "writeRatings(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 6:
                super(3, obj, n2k.class, "removeRatings", "removeRatings(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 7:
                super(3, obj, n2k.class, "writeFavorites", "writeFavorites(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 8:
                super(3, obj, n2k.class, "removeFavorites", "removeFavorites(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 9:
                super(3, obj, n2k.class, "writeNotes", "writeNotes(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 10:
                super(3, obj, n2k.class, "removeNotes", "removeNotes(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 11:
                super(3, obj, n2k.class, "writeTracking", "writeTracking(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 12:
                super(3, obj, n2k.class, "removeTrackingAll", "removeTrackingAll(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                super(3, obj, n2k.class, "writeTracking", "writeTracking(Lcom/cinopsys/movieshows/core/network/model/wetrakr/WetrakrWriteBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.z;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((rp1) obj4).getClass();
                throw null;
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                bjb.z(str, str2, str3);
                qza qzaVar = (qza) obj4;
                qzaVar.getClass();
                if (((pxa) qzaVar.L.getValue()).e) {
                    i53.A(e9e.r(qzaVar), null, null, new ii(qzaVar, str, str2, str3, null, (byte) 18), 3);
                }
                return woi.a;
            case 2:
                return ((n2k) obj4).b("sync/tracking/remove", (o6k) obj, (String) obj2, (ja3) obj3);
            case 3:
                return ((n2k) obj4).b("sync/tracking", (o6k) obj, (String) obj2, (ja3) obj3);
            case 4:
                return ((n2k) obj4).b("sync/tracking/remove", (o6k) obj, (String) obj2, (ja3) obj3);
            case 5:
                return ((n2k) obj4).b("sync/ratings", (o6k) obj, (String) obj2, (ja3) obj3);
            case 6:
                return ((n2k) obj4).b("sync/ratings/remove", (o6k) obj, (String) obj2, (ja3) obj3);
            case 7:
                return ((n2k) obj4).b("sync/favorites", (o6k) obj, (String) obj2, (ja3) obj3);
            case 8:
                return ((n2k) obj4).b("sync/favorites/remove", (o6k) obj, (String) obj2, (ja3) obj3);
            case 9:
                return ((n2k) obj4).b("sync/notes", (o6k) obj, (String) obj2, (ja3) obj3);
            case 10:
                return ((n2k) obj4).b("sync/notes/remove", (o6k) obj, (String) obj2, (ja3) obj3);
            case 11:
                return ((n2k) obj4).b("sync/tracking", (o6k) obj, (String) obj2, (ja3) obj3);
            case 12:
                return ((n2k) obj4).b("sync/tracking/remove/all", (o6k) obj, (String) obj2, (ja3) obj3);
            default:
                return ((n2k) obj4).b("sync/tracking", (o6k) obj, (String) obj2, (ja3) obj3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp1(qza qzaVar) {
        super(3, qzaVar, qza.class, "onSaveLocalProfile", "onSaveLocalProfile(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        this.z = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp1(rp1 rp1Var) {
        super(3, rp1Var, rp1.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        this.z = (byte) 0;
    }
}
