package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w5i extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f7i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w5i(f7i f7iVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = f7iVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
        }
        return ((w5i) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        f7i f7iVar = this.z;
        switch (b) {
            case 0:
                w5i w5iVar = new w5i(f7iVar, ja3Var, (byte) 0);
                w5iVar.y = obj;
                return w5iVar;
            case 1:
                w5i w5iVar2 = new w5i(f7iVar, ja3Var, (byte) 1);
                w5iVar2.y = obj;
                return w5iVar2;
            case 2:
                w5i w5iVar3 = new w5i(f7iVar, ja3Var, (byte) 2);
                w5iVar3.y = obj;
                return w5iVar3;
            case 3:
                w5i w5iVar4 = new w5i(f7iVar, ja3Var, (byte) 3);
                w5iVar4.y = obj;
                return w5iVar4;
            case 4:
                w5i w5iVar5 = new w5i(f7iVar, ja3Var, (byte) 4);
                w5iVar5.y = obj;
                return w5iVar5;
            case 5:
                w5i w5iVar6 = new w5i(f7iVar, ja3Var, (byte) 5);
                w5iVar6.y = obj;
                return w5iVar6;
            case 6:
                w5i w5iVar7 = new w5i(f7iVar, ja3Var, (byte) 6);
                w5iVar7.y = obj;
                return w5iVar7;
            case 7:
                w5i w5iVar8 = new w5i(f7iVar, ja3Var, (byte) 7);
                w5iVar8.y = obj;
                return w5iVar8;
            case 8:
                w5i w5iVar9 = new w5i(f7iVar, ja3Var, (byte) 8);
                w5iVar9.y = obj;
                return w5iVar9;
            case 9:
                w5i w5iVar10 = new w5i(f7iVar, ja3Var, (byte) 9);
                w5iVar10.y = obj;
                return w5iVar10;
            case 10:
                w5i w5iVar11 = new w5i(f7iVar, ja3Var, (byte) 10);
                w5iVar11.y = obj;
                return w5iVar11;
            case 11:
                w5i w5iVar12 = new w5i(f7iVar, ja3Var, (byte) 11);
                w5iVar12.y = obj;
                return w5iVar12;
            case 12:
                w5i w5iVar13 = new w5i(f7iVar, ja3Var, (byte) 12);
                w5iVar13.y = obj;
                return w5iVar13;
            default:
                w5i w5iVar14 = new w5i(f7iVar, ja3Var, (byte) 13);
                w5iVar14.y = obj;
                return w5iVar14;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        f7i f7iVar = this.z;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                List list = (List) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wu4 wu4Var = f7iVar.f;
                this.y = null;
                this.x = true;
                wu4Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT show_backend_id, season_number, episode_number, plays, watched_at FROM episodes WHERE is_watched = 1 AND show_backend_id IN (");
                Object objM0 = leg.M0(this, new nw1(lra.q(")", sb, list), list, ja3Var, (byte) 6), wu4Var.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            case 1:
                List list2 = (List) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    mv9 mv9Var = f7iVar.c;
                    this.y = null;
                    this.x = true;
                    obj = mv9Var.f(list2, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Iterable iterable = (Iterable) obj;
                int iQ = kk8.Q(rl2.t0(iterable, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                for (Object obj2 : iterable) {
                    linkedHashMap.put(((n0a) obj2).b, obj2);
                }
                return linkedHashMap;
            case 2:
                List list3 = (List) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var2 = f7iVar.c;
                this.y = null;
                this.x = true;
                return mv9Var2.s(list3, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                List list4 = (List) this.y;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar = f7iVar.n;
                this.y = null;
                this.x = true;
                Object objP = w1jVar.p(list4, this);
                return objP == jc3Var ? jc3Var : objP;
            case 4:
                List list5 = (List) this.y;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar2 = f7iVar.n;
                this.y = null;
                this.x = true;
                Object objO = w1jVar2.o(list5, this);
                return objO == jc3Var ? jc3Var : objO;
            case 5:
                List list6 = (List) this.y;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    mv9 mv9Var3 = f7iVar.c;
                    this.y = null;
                    this.x = true;
                    obj = mv9Var3.f(list6, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Iterable iterable2 = (Iterable) obj;
                int iQ2 = kk8.Q(rl2.t0(iterable2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                for (Object obj3 : iterable2) {
                    linkedHashMap2.put(((n0a) obj3).b, obj3);
                }
                return linkedHashMap2;
            case 6:
                List list7 = (List) this.y;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var4 = f7iVar.c;
                this.y = null;
                this.x = true;
                return mv9Var4.r(list7, this) == jc3Var ? jc3Var : woiVar;
            case 7:
                List list8 = (List) this.y;
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    ate ateVar = f7iVar.d;
                    this.y = null;
                    this.x = true;
                    obj = ateVar.l(list8, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Iterable iterable3 = (Iterable) obj;
                int iQ3 = kk8.Q(rl2.t0(iterable3, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3 >= 16 ? iQ3 : 16);
                for (Object obj4 : iterable3) {
                    linkedHashMap3.put(((cze) obj4).b, obj4);
                }
                return linkedHashMap3;
            case 8:
                List list9 = (List) this.y;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar2 = f7iVar.d;
                this.y = null;
                this.x = true;
                return ateVar2.A(list9, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                List list10 = (List) this.y;
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar3 = f7iVar.d;
                this.y = null;
                this.x = true;
                ateVar3.getClass();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SELECT backend_id, backend_last_updated_at, plays, completed_episodes, specials_completed, last_watched_at FROM shows WHERE backend_id IN (");
                Object objM1 = leg.M0(this, new mud(lra.q(")", sb2, list10), list10, ja3Var, (byte) 11), ateVar3.a, true, false);
                return objM1 == jc3Var ? jc3Var : objM1;
            case 10:
                List list11 = (List) this.y;
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    ate ateVar4 = f7iVar.d;
                    this.y = null;
                    this.x = true;
                    obj = ateVar4.l(list11, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Iterable iterable4 = (Iterable) obj;
                int iQ4 = kk8.Q(rl2.t0(iterable4, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
                for (Object obj5 : iterable4) {
                    linkedHashMap4.put(((cze) obj5).b, obj5);
                }
                return linkedHashMap4;
            case 11:
                List list12 = (List) this.y;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar5 = f7iVar.d;
                this.y = null;
                this.x = true;
                return ateVar5.F(list12, this) == jc3Var ? jc3Var : woiVar;
            case 12:
                List list13 = (List) this.y;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar6 = f7iVar.d;
                this.y = null;
                this.x = true;
                return ateVar6.z(list13, this) == jc3Var ? jc3Var : woiVar;
            default:
                List list14 = (List) this.y;
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar3 = f7iVar.n;
                this.y = null;
                this.x = true;
                Object objT = w1jVar3.t(list14, this);
                return objT == jc3Var ? jc3Var : objT;
        }
    }
}
