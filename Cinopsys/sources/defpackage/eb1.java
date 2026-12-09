package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eb1 extends fu5 implements ut5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(Object obj, byte b) {
        super(2, obj, t69.class, "removeDroppedSeasons", "removeDroppedSeasons(Lcom/cinopsys/movieshows/core/network/model/mdblist/MdblistWriteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = b;
        switch (b) {
            case 10:
                super(2, obj, t69.class, "removeDropped", "removeDropped(Lcom/cinopsys/movieshows/core/network/model/mdblist/MdblistWriteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 11:
                super(2, obj, t69.class, "removeDropped", "removeDropped(Lcom/cinopsys/movieshows/core/network/model/mdblist/MdblistWriteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 12:
                super(2, obj, t69.class, "addDroppedSeasons", "addDroppedSeasons(Lcom/cinopsys/movieshows/core/network/model/mdblist/MdblistWriteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                super(2, obj, t69.class, "addOnHold", "addOnHold(Lcom/cinopsys/movieshows/core/network/model/mdblist/MdblistWriteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 25:
                super(2, obj, zmh.class, "getMovieGenres", "getMovieGenres(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 26:
                super(2, obj, zmh.class, "getTvGenres", "getTvGenres(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x051b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0514 A[LOOP:11: B:92:0x0510->B:94:0x0514, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean zA;
        int i;
        int i2;
        Object value;
        rld rldVar;
        Object value2;
        rld rldVar2;
        Object value3;
        rld rldVar3;
        Object value4;
        rld rldVar4;
        Object value5;
        rld rldVar5;
        Object value6;
        rld rldVar6;
        Object value7;
        rld rldVar7;
        Object value8;
        rld rldVar8;
        Object value9;
        rld rldVar9;
        Object value10;
        rld rldVar10;
        byte b = this.z;
        byte b2 = 6;
        byte b3 = 3;
        um7 um7Var = null;
        byte b4 = 2;
        byte b5 = 8;
        byte bMin = 0;
        bMin = 0;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                s6 s6Var = (s6) obj;
                x81 x81Var = (x81) obj2;
                s6Var.getClass();
                x81Var.getClass();
                m81 m81Var = (m81) obj3;
                m81Var.getClass();
                ce5 ce5Var = m81Var.c;
                String strName = s6Var.name();
                String lowerCase = x81Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                ce5Var.b(new no(strName, lowerCase));
                return woiVar;
            case 1:
                gt5 gt5Var = (gt5) obj2;
                gt5Var.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var);
                return woiVar;
            case 2:
                gt5 gt5Var2 = (gt5) obj2;
                gt5Var2.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var2);
                return woiVar;
            case 3:
                gt5 gt5Var3 = (gt5) obj2;
                gt5Var3.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var3);
                return woiVar;
            case 4:
                gt5 gt5Var4 = (gt5) obj2;
                gt5Var4.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var4);
                return woiVar;
            case 5:
                gt5 gt5Var5 = (gt5) obj2;
                gt5Var5.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var5);
                return woiVar;
            case 6:
                gk5 gk5Var = (gk5) obj;
                gk5 gk5Var2 = (gk5) obj2;
                jk5 jk5Var = (jk5) obj3;
                if (jk5Var.F && (zA = gk5Var2.a()) != gk5Var.a()) {
                    if (zA) {
                        o1d o1dVar = new o1d();
                        ual.T(jk5Var, new ik5(o1dVar, jk5Var, bMin));
                        um7 um7Var2 = (um7) o1dVar.q;
                        if (um7Var2 != null) {
                            um7Var2.a();
                            um7Var = um7Var2;
                        }
                        jk5Var.J = um7Var;
                    } else {
                        um7 um7Var3 = jk5Var.J;
                        if (um7Var3 != null) {
                            um7Var3.b();
                        }
                        jk5Var.J = null;
                    }
                }
                return woiVar;
            case 7:
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                fp7 fp7Var = (fp7) obj3;
                iv ivVar = fp7Var.t;
                int[] iArr = new int[iIntValue2];
                if (((yo7) fp7Var.d.getValue()).j.C(iIntValue)) {
                    ze0.I0(iIntValue, 0, 6, iArr);
                } else {
                    ivVar.d(iIntValue + iIntValue2);
                    int i3 = ivVar.i(iIntValue);
                    if (i3 != -2 && i3 != -1) {
                        if (i3 < 0) {
                            m17.a("Expected positive lane number, got " + i3 + " instead.");
                        }
                        bMin = Math.min(i3, iIntValue2);
                    }
                    int iF = iIntValue;
                    for (int i4 = bMin - 1; -1 < i4; i4--) {
                        iF = ivVar.f(iF, i4);
                        iArr[i4] = iF;
                        if (iF == -1) {
                            ze0.I0(-1, i4, 2, iArr);
                            iArr[bMin] = iIntValue;
                            i = bMin;
                            while (true) {
                                i2 = i + 1;
                                if (i2 < iIntValue2) {
                                    iIntValue = ivVar.e(iIntValue, i2);
                                    iArr[i2] = iIntValue;
                                    i = i2;
                                }
                            }
                        }
                    }
                    iArr[bMin] = iIntValue;
                    i = bMin;
                    while (true) {
                        i2 = i + 1;
                        if (i2 < iIntValue2) {
                            iIntValue = ivVar.e(iIntValue, i2);
                            iArr[i2] = iIntValue;
                            i = i2;
                        }
                    }
                }
                return iArr;
            case 8:
                Object objA = ((mgg) obj3).a((fji) obj, (ja3) obj2);
                return objA == jc3Var ? objA : woiVar;
            case 9:
                bm2 bm2Var = ((t69) obj3).a;
                return bm2Var.e(qo6.c, "sync/seasons/dropped/remove", new n69((la9) obj, (byte) 9), new s69(bm2Var, b3), (ja3) obj2);
            case 10:
                bm2 bm2Var2 = ((t69) obj3).a;
                return bm2Var2.e(qo6.c, "sync/dropped/remove", new n69((la9) obj, b5), new s69(bm2Var2, b4), (ja3) obj2);
            case 11:
                bm2 bm2Var3 = ((t69) obj3).a;
                return bm2Var3.e(qo6.c, "sync/dropped/remove", new n69((la9) obj, b5), new s69(bm2Var3, b4), (ja3) obj2);
            case 12:
                bm2 bm2Var4 = ((t69) obj3).a;
                return bm2Var4.e(qo6.c, "sync/seasons/dropped", new n69((la9) obj, (byte) 10), new ar8(bm2Var4, b2), (ja3) obj2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bm2 bm2Var5 = ((t69) obj3).a;
                return bm2Var5.e(qo6.c, "sync/onhold", new n69((la9) obj, (byte) 11), new ar8(bm2Var5, b5), (ja3) obj2);
            case 14:
                hx4 hx4Var = (hx4) obj;
                zwh zwhVar = (zwh) obj2;
                hx4Var.getClass();
                zwhVar.getClass();
                yec yecVar = (yec) obj3;
                yecVar.getClass();
                i53.A(e9e.r(yecVar), null, null, new ps3((Object) yecVar, (Object) hx4Var, zwhVar.b, (Object) zwhVar, (ja3) null, (byte) 5), 3);
                return woiVar;
            case 15:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                n5g n5gVar = ((xld) obj3).f;
                do {
                    value = n5gVar.getValue();
                    rldVar = (rld) value;
                } while (!n5gVar.i(value, rld.a(rldVar, null, omd.a(rldVar.c, null, null, null, null, num, num2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048527), null, null, false, false, null, 507)));
                return woiVar;
            case 16:
                Double d = (Double) obj;
                Double d2 = (Double) obj2;
                n5g n5gVar2 = ((xld) obj3).f;
                do {
                    value2 = n5gVar2.getValue();
                    rldVar2 = (rld) value2;
                } while (!n5gVar2.i(value2, rld.a(rldVar2, null, omd.a(rldVar2.c, null, null, null, null, null, null, null, null, null, null, null, null, d, d2, null, null, null, null, null, null, 1036287), null, null, false, false, null, 507)));
                return woiVar;
            case 17:
                Integer num3 = (Integer) obj;
                Integer num4 = (Integer) obj2;
                n5g n5gVar3 = ((xld) obj3).f;
                do {
                    value3 = n5gVar3.getValue();
                    rldVar3 = (rld) value3;
                } while (!n5gVar3.i(value3, rld.a(rldVar3, null, omd.a(rldVar3.c, null, null, null, null, null, null, num3, num4, null, null, null, null, null, null, null, null, null, null, null, null, 1048383), null, null, false, false, null, 507)));
                return woiVar;
            case 18:
                Integer num5 = (Integer) obj;
                Integer num6 = (Integer) obj2;
                n5g n5gVar4 = ((xld) obj3).f;
                do {
                    value4 = n5gVar4.getValue();
                    rldVar4 = (rld) value4;
                } while (!n5gVar4.i(value4, rld.a(rldVar4, null, omd.a(rldVar4.c, null, null, null, null, null, null, null, null, num5, num6, null, null, null, null, null, null, null, null, null, null, 1047807), null, null, false, false, null, 507)));
                return woiVar;
            case 19:
                Double d3 = (Double) obj;
                Double d4 = (Double) obj2;
                n5g n5gVar5 = ((xld) obj3).f;
                do {
                    value5 = n5gVar5.getValue();
                    rldVar5 = (rld) value5;
                } while (!n5gVar5.i(value5, rld.a(rldVar5, null, omd.a(rldVar5.c, null, null, null, null, null, null, null, null, null, null, d3, d4, null, null, null, null, null, null, null, null, 1045503), null, null, false, false, null, 507)));
                return woiVar;
            case 20:
                Double d5 = (Double) obj;
                Double d6 = (Double) obj2;
                n5g n5gVar6 = ((xld) obj3).f;
                do {
                    value6 = n5gVar6.getValue();
                    rldVar6 = (rld) value6;
                } while (!n5gVar6.i(value6, rld.a(rldVar6, null, omd.a(rldVar6.c, null, null, null, null, null, null, null, null, null, null, null, null, d5, d6, null, null, null, null, null, null, 1036287), null, null, false, false, null, 507)));
                return woiVar;
            case 21:
                Integer num7 = (Integer) obj;
                Integer num8 = (Integer) obj2;
                n5g n5gVar7 = ((xld) obj3).f;
                do {
                    value7 = n5gVar7.getValue();
                    rldVar7 = (rld) value7;
                } while (!n5gVar7.i(value7, rld.a(rldVar7, null, omd.a(rldVar7.c, null, null, null, null, num7, num8, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048527), null, null, false, false, null, 507)));
                return woiVar;
            case 22:
                Integer num9 = (Integer) obj;
                Integer num10 = (Integer) obj2;
                n5g n5gVar8 = ((xld) obj3).f;
                do {
                    value8 = n5gVar8.getValue();
                    rldVar8 = (rld) value8;
                } while (!n5gVar8.i(value8, rld.a(rldVar8, null, omd.a(rldVar8.c, null, null, null, null, null, null, num9, num10, null, null, null, null, null, null, null, null, null, null, null, null, 1048383), null, null, false, false, null, 507)));
                return woiVar;
            case 23:
                Integer num11 = (Integer) obj;
                Integer num12 = (Integer) obj2;
                n5g n5gVar9 = ((xld) obj3).f;
                do {
                    value9 = n5gVar9.getValue();
                    rldVar9 = (rld) value9;
                } while (!n5gVar9.i(value9, rld.a(rldVar9, null, omd.a(rldVar9.c, null, null, null, null, null, null, null, null, num11, num12, null, null, null, null, null, null, null, null, null, null, 1047807), null, null, false, false, null, 507)));
                return woiVar;
            case 24:
                Double d7 = (Double) obj;
                Double d8 = (Double) obj2;
                n5g n5gVar10 = ((xld) obj3).f;
                do {
                    value10 = n5gVar10.getValue();
                    rldVar10 = (rld) value10;
                } while (!n5gVar10.i(value10, rld.a(rldVar10, null, omd.a(rldVar10.c, null, null, null, null, null, null, null, null, null, null, d7, d8, null, null, null, null, null, null, null, null, 1045503), null, null, false, false, null, 507)));
                return woiVar;
            case 25:
                bm2 bm2Var6 = ((zmh) obj3).a;
                return bm2Var6.e(qo6.b, "genre/movie/list", new b5f((String) obj, (byte) 24), new ymh(bm2Var6, bMin), (ja3) obj2);
            case 26:
                bm2 bm2Var7 = ((zmh) obj3).a;
                return bm2Var7.e(qo6.b, "genre/tv/list", new b5f((String) obj, (byte) 23), new ymh(bm2Var7, (byte) 20), (ja3) obj2);
            case 27:
                Object objM = ((etj) obj3).m((n0a) obj, (ja3) obj2);
                return objM == jc3Var ? objM : woiVar;
            case 28:
                Object objN = ((etj) obj3).n((cze) obj, (ja3) obj2);
                return objN == jc3Var ? objN : woiVar;
            default:
                Object objE = ((ixj) obj3).e((List) obj, (ja3) obj2);
                return objE == jc3Var ? objE : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(ki1 ki1Var, byte b) {
        super(2, ki1Var, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        this.z = b;
        switch (b) {
            case 2:
                super(2, ki1Var, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            case 3:
                super(2, ki1Var, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            case 4:
                super(2, ki1Var, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            case 5:
                super(2, ki1Var, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(yec yecVar) {
        super(2, yecVar, yec.class, "askEpisodeWatchDate", "askEpisodeWatchDate(Lcom/cinopsys/movieshows/ui/screens/progress/EpisodeSheetState;Lcom/cinopsys/movieshows/core/network/model/trakt/TraktEpisode;)V", 0);
        this.z = (byte) 14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(etj etjVar, byte b) {
        super(2, etjVar, etj.class, "retryMovieLater", "retryMovieLater(Lcom/cinopsys/movieshows/core/database/entity/MovieEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = b;
        switch (b) {
            case 28:
                super(2, etjVar, etj.class, "retryShowLater", "retryShowLater(Lcom/cinopsys/movieshows/core/database/entity/ShowEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(ixj ixjVar) {
        super(2, ixjVar, ixj.class, "confirmHidden", "confirmHidden(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = (byte) 29;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eb1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }
}
