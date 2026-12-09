package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ks5 extends fu5 implements wt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks5(yec yecVar) {
        super(4, yecVar, yec.class, "resolvePlexSlug", "resolvePlexSlug(Ljava/lang/String;Ljava/lang/Integer;Lcom/cinopsys/movieshows/data/repository/PlexMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = (byte) 3;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.z;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                return ((os5) obj5).i(((Number) obj2).intValue(), ((Number) obj3).intValue(), (ja3) obj4, (String) obj);
            case 1:
                return ((os5) obj5).i(((Number) obj2).intValue(), ((Number) obj3).intValue(), (ja3) obj4, (String) obj);
            case 2:
                return ((l0a) obj5).u.a((String) obj, (Integer) obj2, (elb) obj3, (ja3) obj4);
            case 3:
                return ((yec) obj5).E.a((String) obj, (Integer) obj2, (elb) obj3, (ja3) obj4);
            case 4:
                return ((qnc) obj5).o.a((String) obj, (Integer) obj2, (elb) obj3, (ja3) obj4);
            case 5:
                return ((wzd) obj5).p.a((String) obj, (Integer) obj2, (elb) obj3, (ja3) obj4);
            case 6:
                return ((bze) obj5).x.a((String) obj, (Integer) obj2, (elb) obj3, (ja3) obj4);
            case 7:
                long jLongValue = ((Number) obj).longValue();
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                bm2 bm2Var = ((tzj) obj5).a;
                return bm2Var.e(qo6.b, bjb.k(jLongValue, "users/", "/followers"), new sw6(iIntValue, iIntValue2, (byte) 20), new drj(bm2Var, (byte) 18), (ja3) obj4);
            default:
                long jLongValue2 = ((Number) obj).longValue();
                int iIntValue3 = ((Number) obj2).intValue();
                int iIntValue4 = ((Number) obj3).intValue();
                bm2 bm2Var2 = ((tzj) obj5).a;
                byte b2 = 19;
                return bm2Var2.e(qo6.b, bjb.k(jLongValue2, "users/", "/following"), new sw6(iIntValue3, iIntValue4, b2), new drj(bm2Var2, b2), (ja3) obj4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ks5(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks5(qnc qncVar) {
        super(4, qncVar, qnc.class, "resolvePlexSlug", "resolvePlexSlug(Ljava/lang/String;Ljava/lang/Integer;Lcom/cinopsys/movieshows/data/repository/PlexMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = (byte) 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks5(Object obj) {
        super(4, obj, os5.class, "fetchUserPage", "fetchUserPage(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = (byte) 1;
    }
}
