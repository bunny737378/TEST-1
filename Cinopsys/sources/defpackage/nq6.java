package defpackage;

import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.data.worker.MirrorWorker;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class nq6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq6(doh dohVar, fj9 fj9Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 12;
        this.y = dohVar;
        this.z = fj9Var;
        this.x = z;
    }

    private final Object z(Object obj) {
        Object value;
        boolean z;
        boolean z2;
        deb debVar;
        Object objA;
        String message;
        Object value2;
        Object value3;
        fua fuaVar = (fua) this.z;
        n5g n5gVar = fuaVar.q;
        hc3 hc3Var = (hc3) this.y;
        boolean z3 = this.x;
        byte b = 1;
        ja3 ja3Var = null;
        if (!z3) {
            d26.N(obj);
            do {
                value = n5gVar.getValue();
                z = fuaVar.o;
                z2 = fuaVar.p;
                debVar = deb.v;
            } while (!n5gVar.i(value, fta.a((fta) value, true, true, true, true, true, true, true, z, z2, null, null, false, null, null, null, null, true, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, debVar, null, debVar, false, false, false, null, null, -66048, 191487)));
            ixb ixbVar = fuaVar.c;
            String str = fuaVar.n;
            this.y = hc3Var;
            this.x = true;
            objA = ixbVar.a(str, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objA = ((dcd) obj).q;
        }
        if (!(objA instanceof acd)) {
            sui suiVar = (sui) objA;
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, fta.a((fta) value3, false, false, false, false, false, false, false, false, false, suiVar, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -514, 196607)));
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 5), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 6), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 7), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 8), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 9), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 10), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 11), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 12), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, b), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 2), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 3), 3);
            i53.A(hc3Var, null, null, new kta(fuaVar, ja3Var, (byte) 4), 3);
        }
        Throwable thA = dcd.a(objA);
        if (thA != null) {
            if (thA instanceof svb) {
                message = "User not found";
            } else if (thA instanceof kwb) {
                message = "Private profile";
            } else {
                message = thA.getMessage();
                if (message == null) {
                    message = "Failed to load profile";
                }
            }
            String str2 = message;
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, fta.a((fta) value2, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, str2, null, -2, 196607)));
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws d41 {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((nq6) v((ja3) obj2, (hqd) obj)).x(woiVar);
            case 4:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3.q;
            case 6:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((nq6) v((ja3) obj2, (fji) obj)).x(woiVar);
            case 11:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((nq6) v((ja3) obj2, (pfi) obj)).x(woiVar);
            case 15:
                return ((nq6) v((ja3) obj2, (dp9) obj)).x(woiVar);
            case 16:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((nq6) v((ja3) obj2, (maa) obj)).x(woiVar);
            case 20:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            default:
                return ((nq6) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = 2;
        switch (this.w) {
            case 0:
                return new nq6((byte) 0, ja3Var, this.y, this.z);
            case 1:
                return new nq6((byte) 1, ja3Var, this.y, this.z);
            case 2:
                return new nq6(b, ja3Var, (q97) this.y, (qpb) this.z);
            case 3:
                nq6 nq6Var = new nq6((ml7) this.z, ja3Var, (byte) 3);
                nq6Var.y = obj;
                return nq6Var;
            case 4:
                return new nq6((byte) 4, ja3Var, this.y, this.z);
            case 5:
                return new nq6((byte) 5, ja3Var, this.y, this.z);
            case 6:
                return new nq6((byte) 6, ja3Var, this.y, this.z);
            case 7:
                return new nq6((byte) 7, ja3Var, this.y, this.z);
            case 8:
                return new nq6((byte) 8, ja3Var, this.y, this.z);
            case 9:
                return new nq6((byte) 9, ja3Var, this.y, this.z);
            case 10:
                nq6 nq6Var2 = new nq6((MainActivity) this.z, ja3Var, (byte) 10);
                nq6Var2.y = obj;
                return nq6Var2;
            case 11:
                nq6 nq6Var3 = new nq6((qi8) this.z, ja3Var, (byte) 11);
                nq6Var3.y = obj;
                return nq6Var3;
            case 12:
                return new nq6((doh) this.y, (fj9) this.z, this.x, ja3Var);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new nq6((byte) 13, ja3Var, this.y, this.z);
            case 14:
                nq6 nq6Var4 = new nq6(b, ja3Var);
                nq6Var4.z = obj;
                return nq6Var4;
            case 15:
                nq6 nq6Var5 = new nq6((MirrorWorker) this.z, ja3Var, (byte) 15);
                nq6Var5.y = obj;
                return nq6Var5;
            case 16:
                return new nq6((byte) 16, ja3Var, this.y, this.z);
            case 17:
                return new nq6((byte) 17, ja3Var, this.y, this.z);
            case 18:
                return new nq6((byte) 18, ja3Var, this.y, this.z);
            case 19:
                nq6 nq6Var6 = new nq6((t9a) this.z, ja3Var, (byte) 19);
                nq6Var6.y = obj;
                return nq6Var6;
            case 20:
                return new nq6((byte) 20, ja3Var, this.y, this.z);
            case 21:
                return new nq6((byte) 21, ja3Var, this.y, this.z);
            case 22:
                return new nq6((byte) 22, ja3Var, this.y, this.z);
            case 23:
                nq6 nq6Var7 = new nq6((fua) this.z, ja3Var, (byte) 23);
                nq6Var7.y = obj;
                return nq6Var7;
            case 24:
                return new nq6((byte) 24, ja3Var, this.y, this.z);
            case 25:
                return new nq6((byte) 25, ja3Var, this.y, this.z);
            case 26:
                return new nq6((byte) 26, ja3Var, this.y, this.z);
            case 27:
                return new nq6((byte) 27, ja3Var, this.y, this.z);
            case 28:
                return new nq6(this.x, (s9g) this.y, this.z, ja3Var);
            default:
                return new nq6((byte) 29, ja3Var, this.y, this.z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:313:0x0714  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws d41 {
        Object objX;
        Object objC;
        boolean z;
        Object value;
        Object value2;
        byte b;
        Iterable iterable;
        Object next;
        String str;
        ArrayList arrayList;
        woi woiVar;
        String strConcat;
        woi woiVar2;
        boolean z2;
        Integer num;
        Iterator it;
        Object value3;
        c8a c8aVar;
        Object objG;
        Object objH;
        byte b2 = this.w;
        rrh rrhVar = rrh.a;
        int i = 10;
        woi woiVar3 = woi.a;
        jc3 jc3Var = jc3.q;
        byte b3 = 1;
        switch (b2) {
            case 0:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c60 c60Var = (c60) this.y;
                up6 up6Var = (up6) this.z;
                this.x = true;
                Object objP = c60Var.p(up6Var, this);
                return objP == jc3Var ? jc3Var : objP;
            case 1:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    if (((Boolean) ((e4a) this.y).getValue()).booleanValue()) {
                        this.x = true;
                        if (bf3.p(200L, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar3;
                }
                if (!z4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((e4a) this.z).setValue(Boolean.TRUE);
                return woiVar3;
            case 2:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        objX = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarB = ((q97) this.y).c.b();
                this.x = true;
                objX = bf3.x(rg5VarB, this);
                if (objX == jc3Var) {
                    return jc3Var;
                }
                t3a t3aVar = (t3a) objX;
                if (t3aVar != null && (objC = t3aVar.c((qpb) this.z)) != null) {
                    return objC;
                }
                return null;
            case 3:
                ml7 ml7Var = (ml7) this.z;
                hqd hqdVar = (hqd) this.y;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    dl7 dl7Var = new dl7(hqdVar, ml7Var, (byte) 0);
                    pq6 pq6Var = ml7.u;
                    int i2 = ((xk7) ml7Var.d.getValue()).j * 100;
                    w04 w04Var = ((xk7) ml7Var.d.getValue()).i;
                    this.y = null;
                    this.x = true;
                    if (wj7.r(dl7Var, 0, 0, i2, w04Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar3;
            case 4:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    omb ombVar = (omb) this.y;
                    tm7 tm7Var = new tm7((u2b) this.z, null);
                    this.x = true;
                    if (zr4.v(ombVar, tm7Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar3;
            case 5:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                pp7 pp7Var = (pp7) this.y;
                kd kdVar = (kd) this.z;
                this.x = true;
                ikb.a(pp7Var, kdVar, this);
                return jc3Var;
            case 6:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    ba0 ba0VarW = e77.W(new vx1((xqe) this.y, b3));
                    mu4 mu4Var = new mu4(2, null, (byte) 26);
                    this.x = true;
                    if (bf3.w(ba0VarW, mu4Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                e4a e4aVar = (e4a) this.z;
                jhd jhdVar = hw7.a;
                e4aVar.setValue(Boolean.TRUE);
                return woiVar3;
            case 7:
                Map map = (Map) this.z;
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    ba0 ba0VarR = cd9.r(4, ((d28) this.y).i, ql2.y1(map.keySet()), map);
                    c28 c28Var = c28.t;
                    this.x = true;
                    if (ba0VarR.a(c28Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar3;
            case 8:
                zi8 zi8Var = (zi8) this.z;
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    ba0 ba0VarS = cd9.s(4, ((d28) this.y).i, ql2.y1(zi8Var.keySet()), zi8Var);
                    c28 c28Var2 = c28.u;
                    this.x = true;
                    if (ba0VarS.a(c28Var2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar3;
            case 9:
                s98 s98Var = (s98) this.y;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Uri uri = (Uri) this.z;
                ef8 ef8Var = s98.g;
                s98Var.getClass();
                try {
                    Cursor cursorQuery = s98Var.b.getContentResolver().query(DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)), new String[]{"mime_type"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            z = cursorQuery.moveToFirst() && e77.i(cursorQuery.getString(0), "vnd.android.document/directory");
                            cursorQuery.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                nal.g(cursorQuery, th);
                                throw th2;
                            }
                        }
                    } else {
                        z = false;
                    }
                } catch (Throwable unused) {
                    z = true;
                }
                if (!z) {
                    throw new d41(null, true);
                }
                g71 g71Var = s98Var.c;
                wv0 wv0Var = s98Var.a;
                this.x = true;
                Object objA = g71Var.i.a(new p61(wv0Var, g71Var, null), this);
                return objA == jc3Var ? jc3Var : objA;
            case 10:
                MainActivity mainActivity = (MainActivity) this.z;
                fji fjiVar = (fji) this.y;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ey6 ey6Var = mainActivity.a0;
                if (ey6Var == null) {
                    e77.X("inAppReviewManager");
                    throw null;
                }
                this.y = null;
                this.x = true;
                Object objA2 = ey6Var.a(mainActivity, fjiVar, this);
                return objA2 == jc3Var ? jc3Var : objA2;
            case 11:
                qi8 qi8Var = (qi8) this.z;
                n5g n5gVar = qi8Var.j;
                boolean z14 = this.x;
                try {
                    if (!z14) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                            ((li8) value2).getClass();
                        } while (!n5gVar.i(value2, new li8(true)));
                        d82 d82Var = qi8Var.c;
                        this.y = null;
                        this.x = true;
                        if (d82Var.b(null, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z14) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        Object obj2 = ((dcd) obj).q;
                    }
                    break;
                } catch (Throwable unused2) {
                }
                do {
                    value = n5gVar.getValue();
                    ((li8) value).getClass();
                } while (!n5gVar.i(value, new li8(false)));
                return woiVar3;
            case 12:
                d26.N(obj);
                doh dohVar = (doh) this.y;
                List list = dohVar != null ? dohVar.a : null;
                mp4 mp4Var = mp4.q;
                if (list == null) {
                    list = mp4Var;
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    gj9 gj9Var = (gj9) it2.next();
                    gj9Var.getClass();
                    List<ne6> list2 = gj9Var.c;
                    list2.getClass();
                    if (list2.isEmpty()) {
                        iterable = mp4Var;
                        b = b3;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        o1d o1dVar = new o1d();
                        o1dVar.q = new ArrayList();
                        for (ne6 ne6Var : list2) {
                            String str2 = ne6Var.d;
                            byte b4 = b3;
                            String str3 = ne6Var.i;
                            if (!e77.i(str2, "episode") || ne6Var.a() || str3 == null) {
                                k2a.H(o1dVar, arrayList3);
                                arrayList3.add(new oj9(ne6Var));
                            } else if (((List) o1dVar.q).isEmpty() || e77.i(((ne6) ql2.S0((List) o1dVar.q)).i, str3)) {
                                ((Collection) o1dVar.q).add(ne6Var);
                            } else {
                                k2a.H(o1dVar, arrayList3);
                                ((Collection) o1dVar.q).add(ne6Var);
                            }
                            b3 = b4;
                        }
                        b = b3;
                        k2a.H(o1dVar, arrayList3);
                        iterable = arrayList3;
                    }
                    mx6 mx6VarH0 = ayc.h0(iterable);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : iterable) {
                        if (obj3 instanceof nj9) {
                            arrayList4.add(obj3);
                        }
                    }
                    int iQ = kk8.Q(rl2.t0(arrayList4, i));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                    int size = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList4.get(i3);
                        i3++;
                        nj9 nj9Var = (nj9) obj4;
                        String str4 = ((ne6) ql2.K0(nj9Var.a)).a;
                        List list3 = nj9Var.a;
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            String str5 = ((ne6) it3.next()).b;
                            gu3 gu3Var = gu3.a;
                            if (gu3.s(str5)) {
                                str5 = null;
                            }
                            o37 o37VarE = str5 != null ? gu3.E(str5) : null;
                            if (o37VarE != null) {
                                arrayList5.add(o37VarE);
                            }
                        }
                        Iterator it4 = it2;
                        mp4 mp4Var2 = mp4Var;
                        ArrayList arrayList6 = new ArrayList(rl2.t0(list3, 10));
                        Iterator it5 = list3.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                ne6 ne6Var2 = (ne6) it5.next();
                                Iterator it6 = it5;
                                Integer num2 = ne6Var2.m;
                                if (num2 == null || (num = ne6Var2.n) == null) {
                                    arrayList = arrayList4;
                                } else {
                                    arrayList6.add(new k3b(num2, num));
                                    it5 = it6;
                                    arrayList4 = arrayList4;
                                }
                            } else {
                                arrayList = arrayList4;
                                List listY1 = ql2.y1(ql2.C1(arrayList6));
                                ysc yscVar = new ysc((byte) 29);
                                pid pidVar = new pid((byte) 0);
                                gt5[] gt5VarArr = new gt5[2];
                                gt5VarArr[0] = yscVar;
                                gt5VarArr[b] = pidVar;
                                List listN1 = ql2.n1(listY1, v76.y(gt5VarArr));
                                if (!listN1.isEmpty()) {
                                    ArrayList arrayList7 = new ArrayList();
                                    Iterator it7 = listN1.iterator();
                                    while (it7.hasNext()) {
                                        k3b k3bVar = (k3b) it7.next();
                                        List list4 = (List) ql2.T0(arrayList7);
                                        k3b k3bVar2 = list4 != null ? (k3b) ql2.S0(list4) : null;
                                        Iterator it8 = it7;
                                        if (k3bVar2 != null) {
                                            woiVar2 = woiVar3;
                                            if (((Number) k3bVar2.q).intValue() == ((Number) k3bVar.q).intValue() && ((Number) k3bVar2.t).intValue() + 1 == ((Number) k3bVar.t).intValue()) {
                                                ((Collection) ql2.S0(arrayList7)).add(k3bVar);
                                            }
                                            it7 = it8;
                                            woiVar3 = woiVar2;
                                        } else {
                                            woiVar2 = woiVar3;
                                        }
                                        arrayList7.add(bn1.R(k3bVar));
                                        it7 = it8;
                                        woiVar3 = woiVar2;
                                    }
                                    woiVar = woiVar3;
                                    ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList7, 10));
                                    int size2 = arrayList7.size();
                                    int i4 = 0;
                                    while (i4 < size2) {
                                        Object obj5 = arrayList7.get(i4);
                                        int i5 = i4 + 1;
                                        List list5 = (List) obj5;
                                        ArrayList arrayList9 = arrayList7;
                                        k3b k3bVar3 = (k3b) ql2.K0(list5);
                                        int i6 = size2;
                                        int iIntValue = ((Number) k3bVar3.q).intValue();
                                        int iIntValue2 = ((Number) k3bVar3.t).intValue();
                                        int size3 = list5.size();
                                        byte b5 = b;
                                        String strX = lt4.x(iIntValue, iIntValue2);
                                        if (size3 != b5) {
                                            strX = lra.p(strX, "–E", xcg.d1(2, String.valueOf(((Number) ((k3b) ql2.S0(list5)).t).intValue())));
                                        }
                                        arrayList8.add(strX);
                                        size2 = i6;
                                        arrayList7 = arrayList9;
                                        i4 = i5;
                                        b = 1;
                                    }
                                    String strR0 = ql2.R0(ql2.q1(arrayList8, 3), ", ", null, null, null, 62);
                                    strConcat = arrayList8.size() > 3 ? strR0.concat(", …") : strR0;
                                }
                            }
                            woiVar = woiVar3;
                            strConcat = null;
                        }
                        Iterator it9 = list3.iterator();
                        int iIntValue3 = 0;
                        while (it9.hasNext()) {
                            Integer num3 = ((ne6) it9.next()).o;
                            iIntValue3 += num3 != null ? num3.intValue() : 0;
                        }
                        o37 o37Var = (o37) ql2.Z0(arrayList5);
                        if (arrayList5.size() == list3.size()) {
                            ArrayList arrayList10 = new ArrayList(rl2.t0(arrayList5, 10));
                            int size4 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size4) {
                                Object obj6 = arrayList5.get(i7);
                                i7++;
                                ArrayList arrayList11 = arrayList5;
                                o37 o37Var2 = (o37) obj6;
                                int i8 = size4;
                                long j = o37Var2.q;
                                long j2 = j / 60;
                                if ((j ^ 60) < 0 && 60 * j2 != j) {
                                    j2--;
                                }
                                arrayList10.add(Long.valueOf(j2));
                                size4 = i8;
                                arrayList5 = arrayList11;
                            }
                            if (ql2.D1(arrayList10).size() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        linkedHashMap.put(str4, new oid(strConcat, iIntValue3, o37Var, z2));
                        it2 = it4;
                        arrayList4 = arrayList;
                        mp4Var = mp4Var2;
                        woiVar3 = woiVar;
                        b = 1;
                    }
                    Iterator it10 = it2;
                    mp4 mp4Var3 = mp4Var;
                    woi woiVar4 = woiVar3;
                    tdb tdbVarL0 = ayc.l0(linkedHashMap);
                    Iterator it11 = list2.iterator();
                    int iIntValue4 = 0;
                    while (it11.hasNext()) {
                        Integer num4 = ((ne6) it11.next()).o;
                        iIntValue4 += num4 != null ? num4.intValue() : 0;
                    }
                    ArrayList arrayList12 = new ArrayList(rl2.t0(list2, 10));
                    Iterator it12 = list2.iterator();
                    while (it12.hasNext()) {
                        arrayList12.add(yg7.b0((ne6) it12.next()));
                    }
                    int size5 = ql2.y1(ql2.C1(arrayList12)).size();
                    ArrayList arrayList13 = new ArrayList();
                    for (Object obj7 : list2) {
                        ne6 ne6Var3 = (ne6) obj7;
                        if (e77.i(ne6Var3.d, "movie") ? gj9Var.e.contains(ne6Var3.e) : ql2.E0(gj9Var.f, ne6Var3.i)) {
                            arrayList13.add(obj7);
                        }
                    }
                    ArrayList arrayList14 = new ArrayList(rl2.t0(arrayList13, 10));
                    int size6 = arrayList13.size();
                    int i9 = 0;
                    while (i9 < size6) {
                        Object obj8 = arrayList13.get(i9);
                        i9++;
                        arrayList14.add(yg7.b0((ne6) obj8));
                    }
                    deb debVarM0 = ayc.m0(arrayList14);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj9 : list2) {
                        if (hashSet.add(yg7.b0((ne6) obj9))) {
                            arrayList15.add(obj9);
                        }
                    }
                    mx6 mx6VarH1 = ayc.h0(arrayList15);
                    Iterator it13 = list2.iterator();
                    while (true) {
                        if (it13.hasNext()) {
                            next = it13.next();
                            ne6 ne6Var4 = (ne6) next;
                            String str6 = ne6Var4.p;
                            if ((str6 == null || str6.length() == 0) && ((str = ne6Var4.r) == null || str.length() == 0)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    ne6 ne6Var5 = (ne6) next;
                    if (ne6Var5 == null) {
                        ne6Var5 = (ne6) ql2.K0(list2);
                    }
                    arrayList2.add(new kj9(gj9Var, mx6VarH0, tdbVarL0, iIntValue4, size5, debVarM0, mx6VarH1, ne6Var5));
                    it2 = it10;
                    i = 10;
                    mp4Var = mp4Var3;
                    woiVar3 = woiVar4;
                    b3 = 1;
                }
                woi woiVar5 = woiVar3;
                mx6 mx6VarH2 = ayc.h0(arrayList2);
                n5g n5gVar2 = ((fj9) this.z).c;
                boolean z15 = this.x;
                while (true) {
                    Object value4 = n5gVar2.getValue();
                    boolean z16 = z15;
                    if (n5gVar2.i(value4, ej9.a((ej9) value4, false, null, mx6VarH2, z15, null, 18))) {
                        return woiVar5;
                    }
                    z15 = z16;
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                it7 it7Var = (it7) this.y;
                Object obj10 = ((o1d) this.z).q;
                this.x = true;
                return it7Var.p(obj10, this) == jc3Var ? jc3Var : woiVar3;
            case 14:
                pfi pfiVar = (pfi) this.z;
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    List list6 = vp9.b;
                    ArrayList arrayList16 = new ArrayList(rl2.t0(list6, 10));
                    Iterator it14 = list6.iterator();
                    while (it14.hasNext()) {
                        arrayList16.add(((tp9) it14.next()).a);
                    }
                    it = ql2.g1(arrayList16, "mirror_changed").iterator();
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.y;
                    d26.N(obj);
                }
                while (it.hasNext()) {
                    String strP = bjb.p("DROP TABLE IF EXISTS temp.", (String) it.next());
                    this.z = pfiVar;
                    this.y = it;
                    this.x = true;
                    if (ayc.x(pfiVar, strP, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar3;
            case 15:
                dp9 dp9Var = (dp9) this.y;
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ef8 ef8Var2 = MirrorWorker.i;
                if (dp9Var.e.s.size() <= 50) {
                    return woiVar3;
                }
                MirrorWorker mirrorWorker = (MirrorWorker) this.z;
                wv0 wv0Var2 = dp9Var.c;
                this.y = null;
                this.x = true;
                return mirrorWorker.h(wv0Var2, this) == jc3Var ? jc3Var : woiVar3;
            case 16:
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l0a l0aVar = (l0a) this.y;
                String str7 = (String) this.z;
                this.x = true;
                return l0aVar.m(str7, this) == jc3Var ? jc3Var : woiVar3;
            case 17:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(90000L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z21) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar3 = ((l8a) this.y).h;
                Set set = (Set) this.z;
                do {
                    value3 = n5gVar3.getValue();
                    c8aVar = (c8a) value3;
                } while (!n5gVar3.i(value3, c8a.a(c8aVar, jk8.U(c8aVar.a, set), null, null, null, null, null, 0, 0, 254)));
                return woiVar3;
            case 18:
                boolean z22 = this.x;
                if (z22) {
                    if (z22) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l8a l8aVar = (l8a) this.y;
                uqi uqiVar = l8aVar.b;
                wv0 wv0Var3 = l8aVar.g;
                List list7 = (List) this.z;
                this.x = true;
                return uqiVar.f(wv0Var3, list7, this) == jc3Var ? jc3Var : woiVar3;
            case 19:
                t9a t9aVar = (t9a) this.z;
                maa maaVar = (maa) this.y;
                boolean z23 = this.x;
                if (z23) {
                    if (!z23) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG = obj;
                    return new o1g((zv6) objG, t9a.d(t9aVar.a, maaVar.d.a()), bo3.v);
                }
                d26.N(obj);
                x1g x1gVar = maaVar.e;
                if (x1gVar == null) {
                    ds.r("body == null");
                    return null;
                }
                this.y = maaVar;
                this.x = true;
                objG = t9aVar.g(x1gVar, this);
                if (objG == jc3Var) {
                    return jc3Var;
                }
                return new o1g((zv6) objG, t9a.d(t9aVar.a, maaVar.d.a()), bo3.v);
            case 20:
                boolean z24 = this.x;
                if (z24) {
                    if (z24) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nrd nrdVar = ((tca) this.y).a;
                ut5 ut5Var = (ut5) this.z;
                this.x = true;
                return nrdVar.g(k4a.t, ut5Var, this) == jc3Var ? jc3Var : woiVar3;
            case 21:
                rja rjaVar = (rja) this.y;
                boolean z25 = this.x;
                if (!z25) {
                    d26.N(obj);
                    csb csbVar = rjaVar.b;
                    sja sjaVar = (sja) this.z;
                    this.x = true;
                    if (csbVar.d(sjaVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z25) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kck kckVar = (kck) rjaVar.f;
                kckVar.getClass();
                ef8 ef8Var3 = NotificationCheckWorker.p;
                bki.Y(kckVar.a);
                return woiVar3;
            case 22:
                fua fuaVar = (fua) this.z;
                ArrayList arrayList17 = (ArrayList) this.y;
                boolean z26 = this.x;
                try {
                    if (!z26) {
                        ArrayList arrayListV = tb2.v(obj);
                        int size7 = arrayList17.size();
                        int i10 = 0;
                        while (i10 < size7) {
                            Object obj11 = arrayList17.get(i10);
                            i10++;
                            rvb rvbVar = (rvb) obj11;
                            Integer num5 = rvbVar.i;
                            k3b k3bVar4 = num5 != null ? new k3b(rvbVar.a, new Integer(num5.intValue())) : null;
                            if (k3bVar4 != null) {
                                arrayListV.add(k3bVar4);
                            }
                        }
                        Map mapB0 = jk8.b0(arrayListV);
                        Map map2 = mapB0.isEmpty() ? null : mapB0;
                        cd9 cd9Var = fuaVar.h;
                        ArrayList arrayList18 = new ArrayList(rl2.t0(arrayList17, 10));
                        int size8 = arrayList17.size();
                        int i11 = 0;
                        while (i11 < size8) {
                            Object obj12 = arrayList17.get(i11);
                            i11++;
                            arrayList18.add(((rvb) obj12).a);
                        }
                        this.x = true;
                        objH = cd9Var.h(arrayList18, map2, this);
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z26) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objH = obj;
                    }
                    return (Map) objH;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(fuaVar.m.a, "Failed to fetch watched show artwork", e2);
                    return np4.q;
                }
            case 23:
                return z(obj);
            case 24:
                boolean z27 = this.x;
                if (z27) {
                    if (z27) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nma nmaVar = ((qza) this.y).d;
                ArrayList arrayListU0 = rl2.u0(((Map) this.z).values());
                ArrayList arrayList19 = new ArrayList(rl2.t0(arrayListU0, 10));
                int size9 = arrayListU0.size();
                int i12 = 0;
                while (i12 < size9) {
                    Object obj13 = arrayListU0.get(i12);
                    i12++;
                    pb8 pb8Var = (pb8) obj13;
                    pb8Var.getClass();
                    arrayList19.add(new l58(pb8Var.c, pb8Var.r, pb8Var.d));
                }
                this.x = true;
                return nmaVar.l(arrayList19, this) == jc3Var ? jc3Var : woiVar3;
            case 25:
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                k65 k65Var = ((igb) this.y).e;
                String str8 = (String) this.z;
                this.x = true;
                k65Var.getClass();
                Object objM = k65Var.m(wh9.z, str8, rrhVar, this);
                if (objM != jc3Var) {
                    objM = woiVar3;
                }
                return objM == jc3Var ? jc3Var : woiVar3;
            case 26:
                boolean z29 = this.x;
                if (z29) {
                    if (z29) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                k65 k65Var2 = ((vgb) this.y).e;
                String str9 = (String) this.z;
                this.x = true;
                k65Var2.getClass();
                Object objM2 = k65Var2.m(wh9.z, str9, rrhVar, this);
                if (objM2 != jc3Var) {
                    objM2 = woiVar3;
                }
                return objM2 == jc3Var ? jc3Var : woiVar3;
            case 27:
                boolean z30 = this.x;
                if (z30) {
                    if (z30) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                inb inbVar = (inb) this.y;
                qfi qfiVar = (qfi) this.z;
                if (qfiVar == null) {
                    qfiVar = qfi.q;
                }
                this.x = true;
                return inbVar.e(qfiVar, this) == jc3Var ? jc3Var : woiVar3;
            case 28:
                Object obj14 = this.z;
                d26.N(obj);
                boolean z31 = this.x;
                s9g s9gVar = (s9g) this.y;
                if (z31) {
                    Boolean bool = Boolean.FALSE;
                    s9gVar.getClass();
                    obj14.getClass();
                    s9gVar.a = obj14;
                    s9gVar.b.setValue(bool);
                } else {
                    s9gVar.getClass();
                    obj14.getClass();
                    if (s9gVar.a == obj14) {
                        s9gVar.a = null;
                        s9gVar.b.setValue(null);
                    }
                }
                return woiVar3;
            default:
                qx3 qx3Var = (qx3) this.y;
                List list8 = (List) this.z;
                boolean z32 = this.x;
                if (z32) {
                    if (z32) {
                        d26.N(obj);
                        return woiVar3;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((c4b) qx3Var.e.u).h() <= list8.size() - 1) {
                    return woiVar3;
                }
                int size10 = list8.size() - 1;
                int i13 = size10 < 0 ? 0 : size10;
                this.x = true;
                return u2b.u(qx3Var, i13, this) == jc3Var ? jc3Var : woiVar3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nq6(int i, ja3 ja3Var) {
        super(i, ja3Var);
        this.w = (byte) 14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nq6(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nq6(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq6(boolean z, s9g s9gVar, Object obj, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 28;
        this.x = z;
        this.y = s9gVar;
        this.z = obj;
    }
}
