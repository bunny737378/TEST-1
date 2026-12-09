package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class jhh {
    public static final Set r = ze0.f1(new String[]{"Director", "Writer", "Screenplay", "Producer", "Executive Producer", "Cinematographer", "Original Music Composer", "Editor"});
    public final zmh a;
    public final y2j b;
    public final yg3 c;
    public final ew5 d;
    public final stb e;
    public final ahd f;
    public final ate g;
    public final mv9 h;
    public final t0a i;
    public final fdh j;
    public final ob8 k;
    public final nd3 l;
    public final h4d m;
    public final ld8 n;
    public final da3 o;
    public final w7 p;
    public final AtomicBoolean q;

    public jhh(zmh zmhVar, y2j y2jVar, yg3 yg3Var, ew5 ew5Var, stb stbVar, ahd ahdVar, ate ateVar, mv9 mv9Var, t0a t0aVar, fdh fdhVar, ob8 ob8Var, nd3 nd3Var, h4d h4dVar, ld8 ld8Var, da3 da3Var, w7 w7Var) {
        zmhVar.getClass();
        y2jVar.getClass();
        yg3Var.getClass();
        ew5Var.getClass();
        stbVar.getClass();
        ahdVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        t0aVar.getClass();
        fdhVar.getClass();
        ob8Var.getClass();
        nd3Var.getClass();
        h4dVar.getClass();
        ld8Var.getClass();
        da3Var.getClass();
        w7Var.getClass();
        this.a = zmhVar;
        this.b = y2jVar;
        this.c = yg3Var;
        this.d = ew5Var;
        this.e = stbVar;
        this.f = ahdVar;
        this.g = ateVar;
        this.h = mv9Var;
        this.i = t0aVar;
        this.j = fdhVar;
        this.k = ob8Var;
        this.l = nd3Var;
        this.m = h4dVar;
        this.n = ld8Var;
        this.o = da3Var;
        this.p = w7Var;
        new ef8("TmdbExtrasSync");
        this.q = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        rgh rghVar;
        Object objM0;
        Object objM1;
        if (la3Var instanceof rgh) {
            rghVar = (rgh) la3Var;
            int i = rghVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rghVar.x = i - Integer.MIN_VALUE;
            } else {
                rghVar = new rgh(this, la3Var);
            }
        } else {
            rghVar = new rgh(this, la3Var);
        }
        Object obj = rghVar.v;
        int i2 = rghVar.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            rghVar.x = 1;
            Object objM2 = leg.M0(rghVar, new mqi(ja3Var, (byte) 17), this.b.a, false, true);
            if (objM2 != jc3Var) {
                objM2 = woiVar;
            }
            if (objM2 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(obj);
        } else {
            if (i2 == 2) {
                d26.N(obj);
                rghVar.x = 3;
                objM0 = leg.M0(rghVar, new fv9(ja3Var, (byte) 7), this.e.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        rghVar.x = 4;
        objM1 = leg.M0(rghVar, new mu4(ja3Var, (byte) 16), this.d.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        if (objM1 != jc3Var) {
            return jc3Var;
        }
        return woiVar;
        rghVar.x = 2;
        Object objM3 = leg.M0(rghVar, new xc(ja3Var, (byte) 15), this.c.a, false, true);
        if (objM3 != jc3Var) {
            objM3 = woiVar;
        }
        if (objM3 != jc3Var) {
            rghVar.x = 3;
            objM0 = leg.M0(rghVar, new fv9(ja3Var, (byte) 7), this.e.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                rghVar.x = 4;
                objM1 = leg.M0(rghVar, new mu4(ja3Var, (byte) 16), this.d.a, false, true);
                if (objM1 != jc3Var) {
                    objM1 = woiVar;
                }
                if (objM1 != jc3Var) {
                    return woiVar;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var, Integer num, String str) {
        sgh sghVar;
        if (la3Var instanceof sgh) {
            sghVar = (sgh) la3Var;
            int i = sghVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sghVar.x = i - Integer.MIN_VALUE;
            } else {
                sghVar = new sgh(this, la3Var);
            }
        } else {
            sghVar = new sgh(this, la3Var);
        }
        Object objM0 = sghVar.v;
        int i2 = sghVar.x;
        ja3 ja3Var = null;
        boolean z = false;
        if (i2 == 0) {
            d26.N(objM0);
            if (num != null) {
                int iIntValue = num.intValue();
                sghVar.x = 1;
                objM0 = leg.M0(sghVar, new c7(iIntValue, str, ja3Var, (byte) 9), this.c.a, true, false);
                jc3 jc3Var = jc3.q;
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objM0);
        if (objM0 != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if ((defpackage.gu3.A() - r0.longValue()) >= r18.m.c()) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(int r19, defpackage.la3 r20, java.lang.Integer r21, java.lang.String r22) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhh.c(int, la3, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    public final void d(Integer num, String str) {
        if (num == null) {
            return;
        }
        ay3 ay3Var = xc4.a;
        i53.A(this.o, gx3.u, null, new ttg(this, num, str, null, (byte) 5), 2);
    }

    public final void e(Integer num, String str, String str2) {
        boolean zEquals = str.equals("show");
        da3 da3Var = this.o;
        if (zEquals && str2 != null) {
            ay3 ay3Var = xc4.a;
            i53.A(da3Var, gx3.u, null, new ii(this, str2, num, str, null, (byte) 26), 2);
        } else if (num != null) {
            d(num, str);
        } else {
            if (str2 == null) {
                return;
            }
            ay3 ay3Var2 = xc4.a;
            i53.A(da3Var, gx3.u, null, new sec(str, this, str2, (ja3) null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r12 != r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a5, code lost:
    
        if (r12 == r7) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r11, defpackage.la3 r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhh.f(int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(gt5 gt5Var, la3 la3Var) {
        wgh wghVar;
        if (la3Var instanceof wgh) {
            wghVar = (wgh) la3Var;
            int i = wghVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wghVar.x = i - Integer.MIN_VALUE;
            } else {
                wghVar = new wgh(this, la3Var);
            }
        } else {
            wghVar = new wgh(this, la3Var);
        }
        Object objJ = wghVar.v;
        int i2 = wghVar.x;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                wghVar.x = 1;
                objJ = gt5Var.j(wghVar);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            return (ja5) objJ;
        } catch (IOException e) {
            e.getMessage();
            return new ja5(false, new Integer(0));
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    public final String h() {
        return v76.X(this.n, (String) this.l.b.q.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i, la3 la3Var, String str) {
        xgh xghVar;
        jhh jhhVar;
        int i2;
        if (la3Var instanceof xgh) {
            xghVar = (xgh) la3Var;
            int i3 = xghVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xghVar.z = i3 - Integer.MIN_VALUE;
            } else {
                xghVar = new xgh(this, la3Var);
            }
        } else {
            xghVar = new xgh(this, la3Var);
        }
        Object objG = xghVar.x;
        int i4 = xghVar.z;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(objG);
            xghVar.v = i;
            xghVar.z = 1;
            jhhVar = this;
            objG = jhhVar.g(new tgh(jhhVar, i, str, (ja3) null, (byte) 0), xghVar);
            if (objG != jc3Var) {
                i2 = i;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj = xghVar.w;
            d26.N(objG);
            return obj;
        }
        i2 = xghVar.v;
        d26.N(objG);
        jhhVar = this;
        xghVar.w = objG;
        xghVar.v = i2;
        xghVar.z = 2;
        return jhhVar.u((ja5) objG, i2, "movie", xghVar) == jc3Var ? jc3Var : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i, la3 la3Var, String str) {
        ygh yghVar;
        jhh jhhVar;
        int i2;
        if (la3Var instanceof ygh) {
            yghVar = (ygh) la3Var;
            int i3 = yghVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yghVar.z = i3 - Integer.MIN_VALUE;
            } else {
                yghVar = new ygh(this, la3Var);
            }
        } else {
            yghVar = new ygh(this, la3Var);
        }
        Object objG = yghVar.x;
        int i4 = yghVar.z;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(objG);
            yghVar.v = i;
            yghVar.z = 1;
            jhhVar = this;
            objG = jhhVar.g(new tgh(jhhVar, i, str, (ja3) null, (byte) 1), yghVar);
            if (objG != jc3Var) {
                i2 = i;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj = yghVar.w;
            d26.N(objG);
            return obj;
        }
        i2 = yghVar.v;
        d26.N(objG);
        jhhVar = this;
        yghVar.w = objG;
        yghVar.v = i2;
        yghVar.z = 2;
        return jhhVar.u((ja5) objG, i2, "show", yghVar) == jc3Var ? jc3Var : objG;
    }

    public final void k() {
        if (this.q.compareAndSet(false, true)) {
            i53.A(this.o, null, null, new v2h(this, null, (byte) 5), 3).W(new tof((Object) this, (byte) 23));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(int i, la3 la3Var, String str, List list) {
        zgh zghVar;
        if (la3Var instanceof zgh) {
            zghVar = (zgh) la3Var;
            int i2 = zghVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zghVar.A = i2 - Integer.MIN_VALUE;
            } else {
                zghVar = new zgh(this, la3Var);
            }
        } else {
            zghVar = new zgh(this, la3Var);
        }
        Object obj = zghVar.y;
        int i3 = zghVar.A;
        woi woiVar = woi.a;
        fdh fdhVar = this.j;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            zghVar.w = str;
            zghVar.x = list;
            zghVar.v = i;
            zghVar.A = 1;
            if (fdhVar.a(i, str, zghVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = zghVar.v;
        list = zghVar.x;
        str = zghVar.w;
        d26.N(obj);
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new gdh(i, str, (String) it.next()));
            }
            zghVar.w = null;
            zghVar.x = null;
            zghVar.v = i;
            zghVar.A = 2;
            if (fdhVar.c(arrayList, zghVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object m(int i, String str, List list, List list2, long j, la3 la3Var) {
        ahh ahhVar;
        int i2;
        String str2;
        List list3;
        long j2;
        List list4;
        if (la3Var instanceof ahh) {
            ahhVar = (ahh) la3Var;
            int i3 = ahhVar.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ahhVar.C = i3 - Integer.MIN_VALUE;
            } else {
                ahhVar = new ahh(this, la3Var);
            }
        } else {
            ahhVar = new ahh(this, la3Var);
        }
        Object obj = ahhVar.A;
        int i4 = ahhVar.C;
        Object obj2 = woi.a;
        yg3 yg3Var = this.c;
        ja3 ja3Var = null;
        Object obj3 = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            ahhVar.w = str;
            ahhVar.x = list;
            ahhVar.y = list2;
            ahhVar.v = i;
            ahhVar.z = j;
            ahhVar.C = 1;
            Object objM0 = leg.M0(ahhVar, new c7(i, str, ja3Var, (byte) 8), yg3Var.a, false, true);
            if (objM0 != obj3) {
                objM0 = obj2;
            }
            if (objM0 != obj3) {
                i2 = i;
                str2 = str;
                list3 = list2;
                j2 = j;
                list4 = list;
            }
            return obj3;
        }
        if (i4 != 1) {
            if (i4 == 2 || i4 == 3) {
                d26.N(obj);
                return obj2;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = ahhVar.z;
        int i5 = ahhVar.v;
        list3 = ahhVar.y;
        list4 = ahhVar.x;
        String str3 = ahhVar.w;
        d26.N(obj);
        j2 = j3;
        i2 = i5;
        str2 = str3;
        pw7 pw7VarW = bn1.w();
        if (list4 != null) {
            int iIntValue = 0;
            for (Object obj4 : ql2.n1(list4, new y8f((byte) 18))) {
                int i6 = iIntValue + 1;
                if (iIntValue < 0) {
                    bn1.b0();
                    throw null;
                }
                weh wehVar = (weh) obj4;
                int iC = wehVar.c();
                String strD = wehVar.d();
                String strA = wehVar.a();
                String strG = wehVar.g();
                Integer numE = wehVar.e();
                if (numE != null) {
                    iIntValue = numE.intValue();
                }
                int i7 = iIntValue;
                Double dF = wehVar.f();
                Integer numB = wehVar.b();
                pw7VarW.add(new zg3(i2, str2, iC, strD, "cast", strA, null, null, strG, i7, dF, numB != null ? numB.intValue() : 0, j2, 385));
                iIntValue = i6;
            }
        }
        if (list3 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : list3) {
                if (ql2.E0(r, ((cgh) obj5).d())) {
                    arrayList.add(obj5);
                }
            }
            int size = arrayList.size();
            int i8 = 0;
            int i9 = 0;
            while (i8 < size) {
                Object obj6 = arrayList.get(i8);
                i8++;
                int i10 = i9 + 1;
                if (i9 < 0) {
                    bn1.b0();
                    throw null;
                }
                cgh cghVar = (cgh) obj6;
                int iC2 = cghVar.c();
                String strE = cghVar.e();
                String strD2 = cghVar.d();
                String strA2 = cghVar.a();
                String strG2 = cghVar.g();
                Double dF2 = cghVar.f();
                Integer numB2 = cghVar.b();
                pw7VarW.add(new zg3(i2, str2, iC2, strE, "crew", null, strD2, strA2, strG2, i9, dF2, numB2 != null ? numB2.intValue() : 0, j2, 65));
                i9 = i10;
            }
        }
        int i11 = i2;
        long j4 = j2;
        pw7 pw7VarN = bn1.n(pw7VarW);
        if (pw7VarN.isEmpty()) {
            ahhVar.w = null;
            ahhVar.x = null;
            ahhVar.y = null;
            ahhVar.v = i11;
            ahhVar.z = j4;
            ahhVar.C = 3;
            if (n(i11, str2, j4, ahhVar) == obj3) {
                return obj3;
            }
            return obj2;
        }
        ahhVar.w = null;
        ahhVar.x = null;
        ahhVar.y = null;
        ahhVar.v = i11;
        ahhVar.z = j4;
        ahhVar.C = 2;
        if (yg3Var.a(pw7VarN, ahhVar) == obj3) {
            return obj3;
        }
        return obj2;
    }

    public final Object n(int i, String str, long j, la3 la3Var) {
        Object objA = this.c.a(bn1.N(new zg3(i, str, 0, "", "none", null, null, null, null, 0, null, 0, j, 8129)), la3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [mp4] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    public final Object o(int i, String str, List list, long j, la3 la3Var) {
        bhh bhhVar;
        String str2;
        List<lih> list2;
        long j2;
        ?? arrayList;
        int i2 = i;
        if (la3Var instanceof bhh) {
            bhhVar = (bhh) la3Var;
            int i3 = bhhVar.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bhhVar.B = i3 - Integer.MIN_VALUE;
            } else {
                bhhVar = new bhh(this, la3Var);
            }
        } else {
            bhhVar = new bhh(this, la3Var);
        }
        Object obj = bhhVar.z;
        int i4 = bhhVar.B;
        jc3 jc3Var = jc3.q;
        ew5 ew5Var = this.d;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i4 == 0) {
            d26.N(obj);
            bhhVar.w = str;
            bhhVar.x = list;
            bhhVar.v = i2;
            bhhVar.y = j;
            bhhVar.B = 1;
            Object objM0 = leg.M0(bhhVar, new c7(i2, str, ja3Var, (byte) 22), ew5Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                str2 = str;
                list2 = list;
                j2 = j;
            }
            return jc3Var;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = bhhVar.y;
        int i5 = bhhVar.v;
        list2 = bhhVar.x;
        str2 = bhhVar.w;
        d26.N(obj);
        j2 = j3;
        i2 = i5;
        if (list2 != null) {
            arrayList = new ArrayList(rl2.t0(list2, 10));
            for (lih lihVar : list2) {
                arrayList.add(new fw5(i2, lihVar.a(), j2, str2, lihVar.b()));
            }
        } else {
            arrayList = mp4.q;
        }
        if (!arrayList.isEmpty()) {
            bhhVar.w = null;
            bhhVar.x = null;
            bhhVar.v = i2;
            bhhVar.y = j2;
            bhhVar.B = 2;
            Object objM1 = leg.M0(bhhVar, new xg3((byte) 18, ja3Var, ew5Var, arrayList), ew5Var.a, false, true);
            if (objM1 != jc3Var) {
                objM1 = woiVar;
            }
            if (objM1 == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object p(int i, vjh vjhVar, String str, String str2, la3 la3Var) {
        chh chhVar;
        if (la3Var instanceof chh) {
            chhVar = (chh) la3Var;
            int i2 = chhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                chhVar = new chh(this, la3Var);
            }
        } else {
            chhVar = new chh(this, la3Var);
        }
        chh chhVar2 = chhVar;
        Object obj = chhVar2.v;
        int i3 = chhVar2.x;
        if (i3 == 0) {
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            dhh dhhVar = new dhh(vjhVar, str, this, i, str2, gu3.A(), null);
            chhVar2.x = 1;
            Object objA = this.f.a(chhVar2, dhhVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        k();
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object q(int i, String str, List list, long j, la3 la3Var) {
        ehh ehhVar;
        String str2;
        long j2;
        int i2;
        List<klh> list2;
        Collection collection;
        if (la3Var instanceof ehh) {
            ehhVar = (ehh) la3Var;
            int i3 = ehhVar.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ehhVar.B = i3 - Integer.MIN_VALUE;
            } else {
                ehhVar = new ehh(this, la3Var);
            }
        } else {
            ehhVar = new ehh(this, la3Var);
        }
        Object obj = ehhVar.z;
        int i4 = ehhVar.B;
        jc3 jc3Var = jc3.q;
        stb stbVar = this.e;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i4 == 0) {
            d26.N(obj);
            ehhVar.w = str;
            ehhVar.x = list;
            ehhVar.v = i;
            ehhVar.y = j;
            ehhVar.B = 1;
            Object objM0 = leg.M0(ehhVar, new c7(i, str, ja3Var, (byte) 29), stbVar.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                str2 = str;
                j2 = j;
                i2 = i;
                list2 = list;
            }
            return jc3Var;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = ehhVar.y;
        int i5 = ehhVar.v;
        list2 = ehhVar.x;
        String str3 = ehhVar.w;
        d26.N(obj);
        j2 = j3;
        str2 = str3;
        i2 = i5;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(rl2.t0(list2, 10));
            for (klh klhVar : list2) {
                arrayList.add(new ttb(i2, str2, klhVar.a(), klhVar.c(), klhVar.b(), klhVar.d(), j2));
            }
            collection = arrayList;
        } else {
            collection = mp4.q;
        }
        if (!collection.isEmpty()) {
            ehhVar.w = null;
            ehhVar.x = null;
            ehhVar.v = i2;
            ehhVar.y = j2;
            ehhVar.B = 2;
            Object objM1 = leg.M0(ehhVar, new oza((byte) 8, ja3Var, (Object) stbVar, (Object) collection), stbVar.a, false, true);
            if (objM1 != jc3Var) {
                objM1 = woiVar;
            }
            if (objM1 == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0239 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x023a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object r(int i, String str, qfh qfhVar, String str2, la3 la3Var) {
        fhh fhhVar;
        qfh qfhVar2;
        String str3;
        String str4;
        Collection collectionN;
        int i2 = i;
        if (la3Var instanceof fhh) {
            fhhVar = (fhh) la3Var;
            int i3 = fhhVar.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fhhVar.B = i3 - Integer.MIN_VALUE;
            } else {
                fhhVar = new fhh(this, la3Var);
            }
        } else {
            fhhVar = new fhh(this, la3Var);
        }
        Object obj = fhhVar.z;
        int i4 = fhhVar.B;
        jc3 jc3Var = jc3.q;
        y2j y2jVar = this.b;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i4 == 0) {
            d26.N(obj);
            fhhVar.w = str;
            qfhVar2 = qfhVar;
            fhhVar.x = qfhVar2;
            fhhVar.y = str2;
            fhhVar.v = i2;
            fhhVar.B = 1;
            Object objM0 = leg.M0(fhhVar, new nud(i2, str, ja3Var, (byte) 29), y2jVar.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                str3 = str;
                str4 = str2;
            }
            return jc3Var;
        }
        if (i4 != 1) {
            if (i4 == 2 || i4 == 3) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = fhhVar.v;
        String str5 = fhhVar.y;
        qfh qfhVar3 = fhhVar.x;
        String str6 = fhhVar.w;
        d26.N(obj);
        str4 = str5;
        qfhVar2 = qfhVar3;
        str3 = str6;
        int i5 = i2;
        if (qfhVar2 == null) {
            collectionN = mp4.q;
        } else {
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            pw7 pw7VarW = bn1.w();
            List<ynh> listC = qfhVar2.c();
            if (listC != null) {
                for (ynh ynhVar : listC) {
                    Integer numC = ynhVar.c();
                    if (numC != null) {
                        int iIntValue = numC.intValue();
                        String strD = ynhVar.d();
                        if (strD != null) {
                            String strB = ynhVar.b();
                            Integer numA = ynhVar.a();
                            pw7VarW.add(new z2j(i5, str3, iIntValue, strD, strB, "flatrate", numA != null ? numA.intValue() : 0, str4, jA));
                        }
                    }
                }
            }
            List<ynh> listD = qfhVar2.d();
            if (listD != null) {
                for (ynh ynhVar2 : listD) {
                    Integer numC2 = ynhVar2.c();
                    if (numC2 != null) {
                        int iIntValue2 = numC2.intValue();
                        String strD2 = ynhVar2.d();
                        if (strD2 != null) {
                            String strB2 = ynhVar2.b();
                            Integer numA2 = ynhVar2.a();
                            pw7VarW.add(new z2j(i5, str3, iIntValue2, strD2, strB2, "free", numA2 != null ? numA2.intValue() : 0, str4, jA));
                        }
                    }
                }
            }
            List<ynh> listA = qfhVar2.a();
            if (listA != null) {
                for (ynh ynhVar3 : listA) {
                    Integer numC3 = ynhVar3.c();
                    if (numC3 != null) {
                        int iIntValue3 = numC3.intValue();
                        String strD3 = ynhVar3.d();
                        if (strD3 != null) {
                            String strB3 = ynhVar3.b();
                            Integer numA3 = ynhVar3.a();
                            pw7VarW.add(new z2j(i5, str3, iIntValue3, strD3, strB3, "ads", numA3 != null ? numA3.intValue() : 0, str4, jA));
                        }
                    }
                }
            }
            List<ynh> listE = qfhVar2.e();
            if (listE != null) {
                for (ynh ynhVar4 : listE) {
                    Integer numC4 = ynhVar4.c();
                    if (numC4 != null) {
                        int iIntValue4 = numC4.intValue();
                        String strD4 = ynhVar4.d();
                        if (strD4 != null) {
                            String strB4 = ynhVar4.b();
                            Integer numA4 = ynhVar4.a();
                            pw7VarW.add(new z2j(i5, str3, iIntValue4, strD4, strB4, "rent", numA4 != null ? numA4.intValue() : 0, str4, jA));
                        }
                    }
                }
            }
            List<ynh> listB = qfhVar2.b();
            if (listB != null) {
                for (ynh ynhVar5 : listB) {
                    Integer numC5 = ynhVar5.c();
                    if (numC5 != null) {
                        int iIntValue5 = numC5.intValue();
                        String strD5 = ynhVar5.d();
                        if (strD5 != null) {
                            String strB5 = ynhVar5.b();
                            Integer numA5 = ynhVar5.a();
                            pw7VarW.add(new z2j(i5, str3, iIntValue5, strD5, strB5, "buy", numA5 != null ? numA5.intValue() : 0, str4, jA));
                        }
                    }
                }
            }
            collectionN = bn1.n(pw7VarW);
        }
        byte b = 12;
        if (!collectionN.isEmpty()) {
            fhhVar.w = null;
            fhhVar.x = null;
            fhhVar.y = null;
            fhhVar.v = i5;
            fhhVar.B = 2;
            Object objM1 = leg.M0(fhhVar, new ttg(b, ja3Var, y2jVar, collectionN), y2jVar.a, false, true);
            if (objM1 != jc3Var) {
                objM1 = woiVar;
            }
            if (objM1 == jc3Var) {
                return jc3Var;
            }
            return woiVar;
        }
        gu3 gu3Var2 = gu3.a;
        List listN = bn1.N(new z2j(i5, str3, 0, "", null, "none", 0, str4, gu3.A()));
        fhhVar.w = null;
        fhhVar.x = null;
        fhhVar.y = null;
        fhhVar.v = i5;
        fhhVar.B = 3;
        Object objM2 = leg.M0(fhhVar, new ttg(b, ja3Var, y2jVar, listN), y2jVar.a, false, true);
        if (objM2 != jc3Var) {
            objM2 = woiVar;
        }
        if (objM2 == jc3Var) {
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x02c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0, types: [keh] */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r33v0, types: [jhh] */
    public final Object s(int i, cnh cnhVar, long j, la3 la3Var) {
        ghh ghhVar;
        int i2;
        keh kehVar;
        int i3;
        String str;
        long j2 = j;
        if (la3Var instanceof ghh) {
            ghhVar = (ghh) la3Var;
            int i4 = ghhVar.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ghhVar.B = i4 - Integer.MIN_VALUE;
            } else {
                ghhVar = new ghh(this, la3Var);
            }
        } else {
            ghhVar = new ghh(this, la3Var);
        }
        ghh ghhVar2 = ghhVar;
        Object obj = ghhVar2.z;
        int i5 = ghhVar2.B;
        yg3 yg3Var = this.c;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    i3 = ghhVar2.w;
                    j2 = ghhVar2.y;
                    int i6 = ghhVar2.v;
                    kehVar = ghhVar2.x;
                    d26.N(obj);
                    i2 = i6;
                } else if (i5 != 3 && i5 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(obj);
            return woiVar;
        }
        d26.N(obj);
        keh kehVarB = cnhVar.b();
        if (kehVarB == null) {
            zfh zfhVarD = cnhVar.d();
            List listA = zfhVarD != null ? zfhVarD.a() : null;
            zfh zfhVarD2 = cnhVar.d();
            List listB = zfhVarD2 != null ? zfhVarD2.b() : null;
            ghhVar2.x = null;
            ghhVar2.v = i;
            ghhVar2.y = j2;
            ghhVar2.B = 1;
            if (m(i, "show", listA, listB, j2, ghhVar2) != jc3Var) {
                return woiVar;
            }
        } else {
            Integer numG = cnhVar.g();
            int iMin = Math.min(3, numG != null ? numG.intValue() : 3);
            ghhVar2.x = kehVarB;
            ghhVar2.v = i;
            ghhVar2.y = j2;
            ghhVar2.w = iMin;
            ghhVar2.B = 2;
            Object objM0 = leg.M0(ghhVar2, new c7(i, "show", ja3Var, (byte) 8), yg3Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                i2 = i;
                kehVar = kehVarB;
                i3 = iMin;
            }
        }
        return jc3Var;
        long j3 = j2;
        pw7 pw7VarW = bn1.w();
        List listA2 = kehVar.a();
        if (listA2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listA2) {
                Integer numH = ((heh) obj2).h();
                if ((numH != null ? numH.intValue() : 0) >= i3) {
                    arrayList.add(obj2);
                }
            }
            int iIntValue = 0;
            for (Object obj3 : ql2.n1(arrayList, new y8f((byte) 19))) {
                int i7 = iIntValue + 1;
                if (iIntValue < 0) {
                    bn1.b0();
                    throw null;
                }
                heh hehVar = (heh) obj3;
                int iB = hehVar.b();
                String strC = hehVar.c();
                List listG = hehVar.g();
                if (listG != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = listG.iterator();
                    while (it.hasNext()) {
                        String strA = ((teh) it.next()).a();
                        if (strA == null || xcg.X0(strA)) {
                            strA = null;
                        }
                        if (strA != null) {
                            arrayList2.add(strA);
                        }
                    }
                    String strR0 = ql2.R0(ql2.y1(ql2.C1(arrayList2)), ", ", null, null, null, 62);
                    if (xcg.X0(strR0)) {
                        str = null;
                    } else {
                        str = strR0;
                    }
                } else {
                    str = null;
                }
                String strF = hehVar.f();
                Integer numD = hehVar.d();
                if (numD != null) {
                    iIntValue = numD.intValue();
                }
                int i8 = iIntValue;
                Double dE = hehVar.e();
                Integer numA = hehVar.a();
                pw7VarW.add(new zg3(i2, "show", iB, strC, "cast", str, null, null, strF, i8, dE, numA != null ? numA.intValue() : 0, j3, 385));
                iIntValue = i7;
            }
        }
        List listB2 = kehVar.b();
        if (listB2 != null) {
            int i9 = 0;
            for (Object obj4 : listB2) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    ?? r32 = ja3Var;
                    bn1.b0();
                    throw r32;
                }
                neh nehVar = (neh) obj4;
                List listD = nehVar.d();
                if (listD == null) {
                    listD = mp4.q;
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : listD) {
                    qeh qehVar = (qeh) obj5;
                    if (ql2.E0(r, qehVar.b())) {
                        Integer numA2 = qehVar.a();
                        if ((numA2 != null ? numA2.intValue() : 0) >= i3) {
                            arrayList3.add(obj5);
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj6 = arrayList3.get(i11);
                    i11++;
                    ja3 ja3Var2 = ja3Var;
                    if (hashSet.add(((qeh) obj6).b())) {
                        arrayList4.add(obj6);
                    }
                    ja3Var = ja3Var2;
                }
                ja3 ja3Var3 = ja3Var;
                int size2 = arrayList4.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj7 = arrayList4.get(i12);
                    i12++;
                    int iC = nehVar.c();
                    String strE = nehVar.e();
                    String strB = ((qeh) obj7).b();
                    String strA2 = nehVar.a();
                    String strG = nehVar.g();
                    Double dF = nehVar.f();
                    Integer numB = nehVar.b();
                    pw7VarW.add(new zg3(i2, "show", iC, strE, "crew", null, strB, strA2, strG, i9, dF, numB != null ? numB.intValue() : 0, j3, 65));
                }
                i9 = i10;
                ja3Var = ja3Var3;
            }
        }
        ?? r33 = ja3Var;
        int i13 = i2;
        pw7 pw7VarN = bn1.n(pw7VarW);
        if (pw7VarN.isEmpty()) {
            ghhVar2.x = r33;
            ghhVar2.v = i13;
            ghhVar2.y = j3;
            ghhVar2.w = i3;
            ghhVar2.B = 4;
            if (n(i13, "show", j3, ghhVar2) == jc3Var) {
                return jc3Var;
            }
            return woiVar;
        }
        ghhVar2.x = r33;
        ghhVar2.v = i13;
        ghhVar2.y = j3;
        ghhVar2.w = i3;
        ghhVar2.B = 3;
        if (yg3Var.a(pw7VarN, ghhVar2) == jc3Var) {
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(int i, cnh cnhVar, String str, la3 la3Var) {
        hhh hhhVar;
        jhh jhhVar;
        if (la3Var instanceof hhh) {
            hhhVar = (hhh) la3Var;
            int i2 = hhhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hhhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                hhhVar = new hhh(this, la3Var);
            }
        } else {
            hhhVar = new hhh(this, la3Var);
        }
        Object obj = hhhVar.v;
        int i3 = hhhVar.x;
        if (i3 == 0) {
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            jhhVar = this;
            ihh ihhVar = new ihh(cnhVar, str, jhhVar, i, gu3.A(), null);
            hhhVar.x = 1;
            Object objA = jhhVar.f.a(hhhVar, ihhVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            jhhVar = this;
        }
        jhhVar.k();
        return woi.a;
    }

    public final Object u(ja5 ja5Var, int i, String str, la3 la3Var) {
        if (!ja5Var.b() && ja5Var.a().intValue() == 404) {
            gu3 gu3Var = gu3.a;
            Object objN = n(i, str, gu3.A(), la3Var);
            if (objN == jc3.q) {
                return objN;
            }
        }
        return woi.a;
    }
}
