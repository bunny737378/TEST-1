package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p8g {
    public final mv9 a;
    public final wu4 b;
    public final ate c;
    public final w1j d;
    public final ac3 e;
    public final v4a f = new v4a();
    public volatile k3b g;

    public p8g(mv9 mv9Var, wu4 wu4Var, ate ateVar, w1j w1jVar, ac3 ac3Var) {
        this.a = mv9Var;
        this.b = wu4Var;
        this.c = ateVar;
        this.d = w1jVar;
        this.e = ac3Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, la3 la3Var) throws Throwable {
        m8g m8gVar;
        v4a v4aVar;
        v4a v4aVar2;
        v4a v4aVar3;
        List list;
        if (la3Var instanceof m8g) {
            m8gVar = (m8g) la3Var;
            int i2 = m8gVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m8gVar.z = i2 - Integer.MIN_VALUE;
            } else {
                m8gVar = new m8g(this, la3Var);
            }
        } else {
            m8gVar = new m8g(this, la3Var);
        }
        Object objT = m8gVar.x;
        jc3 jc3Var = jc3.q;
        int i3 = m8gVar.z;
        byte b = 1;
        ja3 ja3Var = null;
        try {
            if (i3 == 0) {
                d26.N(objT);
                v4aVar = this.f;
                m8gVar.w = v4aVar;
                m8gVar.v = i;
                m8gVar.z = 1;
                if (v4aVar.c(m8gVar) != jc3Var) {
                }
                return jc3Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = m8gVar.v;
                    v4aVar2 = m8gVar.w;
                    try {
                        d26.N(objT);
                        this.g = new k3b(new Integer(i), (List) objT);
                        list = (List) objT;
                        v4aVar = v4aVar2;
                        v4aVar.g(null);
                        return list;
                    } catch (Throwable th) {
                        th = th;
                        v4aVar2.g(null);
                        throw th;
                    }
                }
                i = m8gVar.v;
                v4aVar3 = m8gVar.w;
                try {
                    d26.N(objT);
                    ay3 ay3Var = xc4.a;
                    h44 h44Var = new h44((List) objT, ja3Var, b);
                    m8gVar.w = v4aVar3;
                    m8gVar.v = i;
                    m8gVar.z = 3;
                    objT = i53.T(ay3Var, h44Var, m8gVar);
                    if (objT != jc3Var) {
                        v4aVar2 = v4aVar3;
                        this.g = new k3b(new Integer(i), (List) objT);
                        list = (List) objT;
                        v4aVar = v4aVar2;
                        v4aVar.g(null);
                        return list;
                    }
                    return jc3Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2 = v4aVar3;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            i = m8gVar.v;
            v4a v4aVar4 = m8gVar.w;
            d26.N(objT);
            v4aVar = v4aVar4;
            k3b k3bVar = this.g;
            if (k3bVar != null) {
                if (((Number) k3bVar.q).intValue() != i) {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    list = (List) k3bVar.t;
                }
                v4aVar.g(null);
                return list;
            }
            ac3 ac3Var = this.e;
            fl0 fl0Var = new fl0(this, i, ja3Var, (byte) 12);
            m8gVar.w = v4aVar;
            m8gVar.v = i;
            m8gVar.z = 2;
            Object objT2 = i53.T(ac3Var, fl0Var, m8gVar);
            if (objT2 != jc3Var) {
                v4aVar3 = v4aVar;
                objT = objT2;
                ay3 ay3Var2 = xc4.a;
                h44 h44Var2 = new h44((List) objT, ja3Var, b);
                m8gVar.w = v4aVar3;
                m8gVar.v = i;
                m8gVar.z = 3;
                objT = i53.T(ay3Var2, h44Var2, m8gVar);
                if (objT != jc3Var) {
                    v4aVar2 = v4aVar3;
                    this.g = new k3b(new Integer(i), (List) objT);
                    list = (List) objT;
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    return list;
                }
            }
            return jc3Var;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(int i, ea8 ea8Var, la3 la3Var) {
        o8g o8gVar;
        ea8 ea8Var2;
        Object objA;
        ea8 ea8Var3;
        List list;
        int i2;
        Object objT;
        int i3 = i;
        if (la3Var instanceof o8g) {
            o8gVar = (o8g) la3Var;
            int i4 = o8gVar.A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o8gVar.A = i4 - Integer.MIN_VALUE;
            } else {
                o8gVar = new o8g(this, la3Var);
            }
        } else {
            o8gVar = new o8g(this, la3Var);
        }
        Object obj = o8gVar.y;
        int i5 = o8gVar.A;
        Object obj2 = jc3.q;
        if (i5 == 0) {
            d26.N(obj);
            ea8Var2 = ea8Var;
            o8gVar.w = ea8Var2;
            o8gVar.v = i3;
            o8gVar.A = 1;
            objA = a(i3, o8gVar);
            if (objA != obj2) {
            }
            return obj2;
        }
        if (i5 == 1) {
            i3 = o8gVar.v;
            ea8 ea8Var4 = o8gVar.w;
            d26.N(obj);
            objA = obj;
            ea8Var2 = ea8Var4;
        } else {
            if (i5 != 2) {
                if (i5 == 3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = o8gVar.v;
            List list2 = o8gVar.x;
            ea8 ea8Var5 = o8gVar.w;
            d26.N(obj);
            list = list2;
            ea8Var3 = ea8Var5;
        }
        k3b k3bVar = (k3b) obj;
        int iIntValue = ((Number) k3bVar.q).intValue();
        int iIntValue2 = ((Number) k3bVar.t).intValue();
        ay3 ay3Var = xc4.a;
        du4 du4Var = new du4(iIntValue, iIntValue2, list, ea8Var3, (ja3) null);
        o8gVar.w = null;
        o8gVar.x = null;
        o8gVar.v = i2;
        o8gVar.A = 3;
        objT = i53.T(ay3Var, du4Var, o8gVar);
        if (objT != obj2) {
            return obj2;
        }
        return objT;
        List list3 = (List) objA;
        bzd bzdVar = new bzd(this, i3, null);
        o8gVar.w = ea8Var2;
        o8gVar.x = list3;
        o8gVar.v = i3;
        o8gVar.A = 2;
        Object objT2 = i53.T(this.e, bzdVar, o8gVar);
        if (objT2 != obj2) {
            ea8Var3 = ea8Var2;
            list = list3;
            obj = objT2;
            i2 = i3;
            k3b k3bVar2 = (k3b) obj;
            int iIntValue3 = ((Number) k3bVar2.q).intValue();
            int iIntValue4 = ((Number) k3bVar2.t).intValue();
            ay3 ay3Var2 = xc4.a;
            du4 du4Var2 = new du4(iIntValue3, iIntValue4, list, ea8Var3, (ja3) null);
            o8gVar.w = null;
            o8gVar.x = null;
            o8gVar.v = i2;
            o8gVar.A = 3;
            objT = i53.T(ay3Var2, du4Var2, o8gVar);
            if (objT != obj2) {
                return objT;
            }
        }
        return obj2;
    }
}
