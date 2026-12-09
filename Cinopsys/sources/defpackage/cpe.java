package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class cpe {
    public final wv0 a;
    public final zi8 b;
    public final gw0 c;
    public final ew0 d;
    public final ef8 e;
    public final n5g f;
    public final oyc g;
    public final roe h;
    public final myc i;
    public final v4a j;
    public long k;
    public final AtomicInteger l;

    /* JADX WARN: Multi-variable type inference failed */
    public cpe(wv0 wv0Var, zi8 zi8Var, gw0 gw0Var, ew0 ew0Var, da3 da3Var) {
        wv0Var.getClass();
        gw0Var.getClass();
        ew0Var.getClass();
        da3Var.getClass();
        this.a = wv0Var;
        this.b = zi8Var;
        this.c = gw0Var;
        this.d = ew0Var;
        this.e = new ef8("SharedLists");
        n5g n5gVarA = o5g.a(new epe(7, null));
        this.f = n5gVarA;
        this.g = rn3.s(n5gVarA);
        roe roeVarA = soe.a(8, 5, null);
        this.h = roeVarA;
        this.i = new myc(roeVarA);
        this.j = new v4a();
        this.l = new AtomicInteger(0);
        i53.A(da3Var, null, null, new l26(this, 0 == true ? 1 : 0, (byte) 25), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var, String str, List list) {
        woe woeVar;
        Object objC;
        if (la3Var instanceof woe) {
            woeVar = (woe) la3Var;
            int i = woeVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                woeVar.z = i - Integer.MIN_VALUE;
            } else {
                woeVar = new woe(this, la3Var);
            }
        } else {
            woeVar = new woe(this, la3Var);
        }
        Object obj = woeVar.x;
        int i2 = woeVar.z;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            uoe uoeVarE = e(str);
            if (uoeVarE != null) {
                if (!uoeVarE.h) {
                    uoeVarE = null;
                }
                if (uoeVarE != null) {
                    dpe dpeVar = (dpe) jk8.R(this.a, this.b);
                    woeVar.v = str;
                    woeVar.z = 1;
                    objC = dpeVar.c(uoeVarE, list, woeVar);
                    if (objC != obj2) {
                    }
                }
            }
            return new acd(new voe());
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj3 = woeVar.w;
            d26.N(obj);
            return obj3;
        }
        str = woeVar.v;
        d26.N(obj);
        objC = ((dcd) obj).q;
        woeVar.v = null;
        woeVar.w = objC;
        woeVar.z = 2;
        return b(str, objC, woeVar) == obj2 ? obj2 : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r7v0, types: [cpe] */
    public final Object b(String str, Object obj, la3 la3Var) {
        xoe xoeVar;
        ?? r10;
        if (la3Var instanceof xoe) {
            xoeVar = (xoe) la3Var;
            int i = xoeVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                xoeVar.z = i - Integer.MIN_VALUE;
            } else {
                xoeVar = new xoe(this, la3Var);
            }
        } else {
            xoeVar = new xoe(this, la3Var);
        }
        Object obj2 = xoeVar.x;
        int i2 = xoeVar.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            boolean z = dcd.a(obj) instanceof voe;
            if (!(obj instanceof acd) || z) {
                xoeVar.v = str;
                xoeVar.w = z ? 1 : 0;
                xoeVar.z = 1;
                r10 = z;
                if (h(true, xoeVar) != jc3Var) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj2);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i3 = xoeVar.w;
        String str2 = xoeVar.v;
        d26.N(obj2);
        r10 = i3;
        str = str2;
        xoeVar.v = null;
        xoeVar.w = r10;
        xoeVar.z = 2;
        return this.h.m(str, xoeVar) == jc3Var ? jc3Var : woiVar;
    }

    public final Object c(la3 la3Var) {
        Set set = gw0.b;
        gw0 gw0Var = this.c;
        wv0 wv0Var = this.a;
        return (!gw0Var.b(wv0Var, ty1.O, null) || this.b.get(wv0Var) == null) ? Boolean.FALSE : this.d.a(wv0Var, la3Var);
    }

    public final void d() {
        i53.y(this.l);
        this.k = 0L;
        epe epeVar = new epe(6, mp4.q);
        n5g n5gVar = this.f;
        n5gVar.getClass();
        n5gVar.n(null, epeVar);
    }

    public final uoe e(String str) {
        str.getClass();
        List list = ((epe) this.f.getValue()).a;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (e77.i(((uoe) obj2).a, str)) {
                obj = obj2;
                break;
            }
        }
        return (uoe) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, la3 la3Var) {
        yoe yoeVar;
        String str2;
        v4a v4aVar;
        if (la3Var instanceof yoe) {
            yoeVar = (yoe) la3Var;
            int i = yoeVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yoeVar.z = i - Integer.MIN_VALUE;
            } else {
                yoeVar = new yoe(this, la3Var);
            }
        } else {
            yoeVar = new yoe(this, la3Var);
        }
        Object obj = yoeVar.x;
        int i2 = yoeVar.z;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            yoeVar.v = str;
            yoeVar.z = 1;
            if (i(1800000L, yoeVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            str = yoeVar.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar = yoeVar.w;
            str2 = yoeVar.v;
            d26.N(obj);
        }
        v4aVar.g(null);
        str = str2;
        return e(str);
        v4a v4aVar2 = this.j;
        if (v4aVar2.e()) {
            yoeVar.v = str;
            yoeVar.w = v4aVar2;
            yoeVar.z = 2;
            if (v4aVar2.c(yoeVar) != obj2) {
                str2 = str;
                v4aVar = v4aVar2;
                v4aVar.g(null);
                str = str2;
            }
            return obj2;
        }
        return e(str);
    }

    public final oyc g() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[Catch: CancellationException -> 0x0136, all -> 0x0149, TryCatch #3 {CancellationException -> 0x0136, blocks: (B:48:0x00c8, B:50:0x00ce, B:53:0x00e0, B:55:0x00e6, B:56:0x00fd, B:57:0x0119, B:61:0x0127, B:45:0x00be, B:47:0x00c2, B:65:0x0135, B:36:0x008e, B:37:0x0092), top: B:78:0x008e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce A[Catch: CancellationException -> 0x0136, all -> 0x0149, LOOP:0: B:50:0x00ce->B:80:?, LOOP_START, TryCatch #3 {CancellationException -> 0x0136, blocks: (B:48:0x00c8, B:50:0x00ce, B:53:0x00e0, B:55:0x00e6, B:56:0x00fd, B:57:0x0119, B:61:0x0127, B:45:0x00be, B:47:0x00c2, B:65:0x0135, B:36:0x008e, B:37:0x0092), top: B:78:0x008e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0 A[Catch: CancellationException -> 0x0136, all -> 0x0149, TryCatch #3 {CancellationException -> 0x0136, blocks: (B:48:0x00c8, B:50:0x00ce, B:53:0x00e0, B:55:0x00e6, B:56:0x00fd, B:57:0x0119, B:61:0x0127, B:45:0x00be, B:47:0x00c2, B:65:0x0135, B:36:0x008e, B:37:0x0092), top: B:78:0x008e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6 A[Catch: CancellationException -> 0x0136, all -> 0x0149, TryCatch #3 {CancellationException -> 0x0136, blocks: (B:48:0x00c8, B:50:0x00ce, B:53:0x00e0, B:55:0x00e6, B:56:0x00fd, B:57:0x0119, B:61:0x0127, B:45:0x00be, B:47:0x00c2, B:65:0x0135, B:36:0x008e, B:37:0x0092), top: B:78:0x008e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fd A[Catch: CancellationException -> 0x0136, all -> 0x0149, TryCatch #3 {CancellationException -> 0x0136, blocks: (B:48:0x00c8, B:50:0x00ce, B:53:0x00e0, B:55:0x00e6, B:56:0x00fd, B:57:0x0119, B:61:0x0127, B:45:0x00be, B:47:0x00c2, B:65:0x0135, B:36:0x008e, B:37:0x0092), top: B:78:0x008e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135 A[Catch: CancellationException -> 0x0136, all -> 0x0149, TRY_ENTER, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0136, blocks: (B:48:0x00c8, B:50:0x00ce, B:53:0x00e0, B:55:0x00e6, B:56:0x00fd, B:57:0x0119, B:61:0x0127, B:45:0x00be, B:47:0x00c2, B:65:0x0135, B:36:0x008e, B:37:0x0092), top: B:78:0x008e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00fd, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(boolean r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cpe.h(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j, la3 la3Var) {
        ape apeVar;
        boolean z;
        if (la3Var instanceof ape) {
            apeVar = (ape) la3Var;
            int i = apeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                apeVar.y = i - Integer.MIN_VALUE;
            } else {
                apeVar = new ape(this, la3Var);
            }
        } else {
            apeVar = new ape(this, la3Var);
        }
        Object objC = apeVar.w;
        int i2 = apeVar.y;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objC);
            apeVar.v = (int) j;
            apeVar.y = 1;
            objC = c(apeVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objC);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = apeVar.v;
        d26.N(objC);
        if (!((Boolean) objC).booleanValue()) {
            d();
            return woiVar;
        }
        if (((epe) this.f.getValue()).a != null) {
            gu3 gu3Var = gu3.a;
            z = gu3.A() - this.k < j;
        }
        if (!z) {
            apeVar.v = (int) j;
            apeVar.y = 2;
            if (h(false, apeVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var, String str, List list) {
        bpe bpeVar;
        Object objA;
        if (la3Var instanceof bpe) {
            bpeVar = (bpe) la3Var;
            int i = bpeVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bpeVar.z = i - Integer.MIN_VALUE;
            } else {
                bpeVar = new bpe(this, la3Var);
            }
        } else {
            bpeVar = new bpe(this, la3Var);
        }
        Object obj = bpeVar.x;
        int i2 = bpeVar.z;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            uoe uoeVarE = e(str);
            if (uoeVarE != null) {
                if (!uoeVarE.i) {
                    uoeVarE = null;
                }
                if (uoeVarE != null) {
                    dpe dpeVar = (dpe) jk8.R(this.a, this.b);
                    bpeVar.v = str;
                    bpeVar.z = 1;
                    objA = dpeVar.a(uoeVarE, list, bpeVar);
                    if (objA != obj2) {
                    }
                }
            }
            return new acd(new voe());
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj3 = bpeVar.w;
            d26.N(obj);
            return obj3;
        }
        str = bpeVar.v;
        d26.N(obj);
        objA = ((dcd) obj).q;
        bpeVar.v = null;
        bpeVar.w = objA;
        bpeVar.z = 2;
        return b(str, objA, bpeVar) == obj2 ? obj2 : objA;
    }
}
