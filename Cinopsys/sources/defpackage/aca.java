package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public final class aca {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public aca(ci7 ci7Var) {
        this.a = (byte) 0;
        this.b = ci7Var;
        zba zbaVar = new zba();
        zbaVar.v = -1;
        this.c = zbaVar;
        b27 b27Var = new b27(ci7Var);
        this.d = b27Var;
        this.e = b27Var;
        oxg oxgVar = b27Var.w0;
        this.f = oxgVar;
        this.g = oxgVar;
        this.h = new p3a();
    }

    public static void a(ArrayList arrayList, ConcurrentLinkedQueue concurrentLinkedQueue, gt5 gt5Var, gt5 gt5Var2) {
        if (arrayList.size() == concurrentLinkedQueue.size()) {
            int i = 0;
            for (Object obj : concurrentLinkedQueue) {
                int i2 = i + 1;
                if (i < 0) {
                    bn1.b0();
                    throw null;
                }
                ccd ccdVar = (ccd) obj;
                if (ccdVar instanceof zbd) {
                    gt5Var.j(((zbd) ccdVar).a());
                    return;
                }
                if (i == concurrentLinkedQueue.size() - 1) {
                    ccdVar.getClass();
                    gt5Var2.j(((bcd) ccdVar).a);
                }
                i = i2;
            }
        }
    }

    public static rr9 b(qr9 qr9Var, rr9 rr9Var) {
        rr9 rr9VarB;
        if (qr9Var instanceof wr9) {
            rr9VarB = ((wr9) qr9Var).b();
            rr9VarB.u = hca.f(rr9VarB);
        } else {
            n71 n71Var = new n71();
            n71Var.u = hca.d(qr9Var);
            n71Var.G = qr9Var;
            n71Var.H = new HashSet();
            rr9VarB = n71Var;
        }
        if (rr9VarB.F) {
            j17.c("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        rr9VarB.A = true;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 != null) {
            rr9Var2.w = rr9VarB;
            rr9VarB.x = rr9Var2;
        }
        rr9Var.x = rr9VarB;
        rr9VarB.w = rr9Var;
        return rr9VarB;
    }

    public static rr9 c(rr9 rr9Var) {
        boolean z = rr9Var.F;
        if (z) {
            l3a l3aVar = hca.a;
            if (!z) {
                j17.c("autoInvalidateRemovedNode called on unattached node");
            }
            hca.a(rr9Var, -1, 2);
            rr9Var.q1();
            rr9Var.k1();
        }
        rr9 rr9Var2 = rr9Var.x;
        rr9 rr9Var3 = rr9Var.w;
        if (rr9Var2 != null) {
            rr9Var2.w = rr9Var3;
            rr9Var.x = null;
        }
        if (rr9Var3 != null) {
            rr9Var3.x = rr9Var2;
            rr9Var.w = null;
        }
        rr9Var3.getClass();
        return rr9Var3;
    }

    public static void m(qr9 qr9Var, qr9 qr9Var2, rr9 rr9Var) {
        if ((qr9Var instanceof wr9) && (qr9Var2 instanceof wr9)) {
            rr9Var.getClass();
            ((wr9) qr9Var2).d(rr9Var);
            if (rr9Var.F) {
                hca.c(rr9Var);
                return;
            } else {
                rr9Var.B = true;
                return;
            }
        }
        if (!(rr9Var instanceof n71)) {
            j17.c("Unknown Modifier.Node type");
            return;
        }
        n71 n71Var = (n71) rr9Var;
        boolean z = n71Var.F;
        if (z) {
            if (!z) {
                j17.c("unInitializeModifier called on unattached node");
            }
            if ((n71Var.u & 8) != 0) {
                ((gt) rn3.T(n71Var)).B();
            }
        }
        n71Var.G = qr9Var2;
        n71Var.u = hca.d(qr9Var2);
        if (n71Var.F) {
            n71Var.t1(false);
        }
        if (rr9Var.F) {
            hca.c(rr9Var);
        } else {
            rr9Var.B = true;
        }
    }

    public final boolean d(int i) {
        return (((rr9) this.g).v & i) != 0;
    }

    public final void e(String str, String str2, boolean z, rzc rzcVar, kob kobVar, gab gabVar, gek gekVar, qjc qjcVar, boolean z2, gt5 gt5Var, vt5 vt5Var) {
        fsc fscVar = (fsc) this.g;
        gob gobVar = new gob(this, str2, str, z, rzcVar, kobVar, gabVar, gekVar, qjcVar, z2, gt5Var, vt5Var);
        synchronized (fscVar) {
            keg kegVar = (keg) fscVar.v;
            etd etdVar = new etd((Object) gobVar, (Object) fscVar, (Object) str, (byte) 16);
            synchronized (kegVar) {
                try {
                    etdVar.b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[Catch: all -> 0x011b, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0010, B:13:0x001e, B:17:0x0035, B:19:0x003b, B:21:0x0041, B:24:0x0049, B:27:0x0056, B:29:0x005d, B:31:0x0065, B:33:0x006b, B:35:0x007f, B:37:0x008a), top: B:80:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[Catch: all -> 0x011b, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0010, B:13:0x001e, B:17:0x0035, B:19:0x003b, B:21:0x0041, B:24:0x0049, B:27:0x0056, B:29:0x005d, B:31:0x0065, B:33:0x006b, B:35:0x007f, B:37:0x008a), top: B:80:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    public final void f(String str, String str2, boolean z, rzc rzcVar, kob kobVar, hjc hjcVar, gt5 gt5Var, vt5 vt5Var) {
        boolean z2;
        kob kobVar2;
        boolean z3;
        y9b y9bVarV;
        rzc rzcVar2;
        hob hobVar;
        gab gabVar;
        gek gekVar;
        x9b x9bVarC;
        qjc qjcVarB;
        rzc rzcVarC;
        hqb hqbVarK;
        rzc rzcVarA;
        gab gabVarE;
        gek gekVarA;
        x9b x9bVarC2;
        x9b x9bVarC3;
        pq6 pq6Var = (pq6) this.j;
        synchronized (this) {
            id8 id8VarX = pq6Var.x(str2);
            z2 = true;
            if (id8VarX == null) {
                kobVar2 = kobVar;
                z3 = kobVar2 == kob.PURCHASE;
                if (id8VarX == null) {
                    y9bVarV = ((ehd) this.i).v(rzcVar.c(), rzcVar.d());
                } else {
                    y9bVarV = null;
                }
                if (z3) {
                    if (y9bVarV != null || (x9bVarC3 = y9bVarV.c()) == null) {
                        hqbVarK = null;
                    } else {
                        hqbVarK = x9bVarC3.k();
                    }
                    if (rzcVar.b() == null || hqbVarK == null) {
                        rzcVar2 = rzcVar;
                        rzcVarA = rzcVar2;
                    } else {
                        rzcVar2 = rzcVar;
                        rzcVarA = rzc.a(rzcVar2, hqbVarK);
                    }
                    if (y9bVarV != null) {
                        gabVarE = y9bVarV.e();
                    } else {
                        gabVarE = null;
                    }
                    qjc qjcVar = ((k90) this.b).a;
                    if (y9bVarV != null || (x9bVarC2 = y9bVarV.c()) == null) {
                        gekVarA = null;
                    } else {
                        fek fekVar = gek.Companion;
                        String strP = x9bVarC2.p();
                        String strN = x9bVarC2.n();
                        fekVar.getClass();
                        gekVarA = fek.a(strP, strN);
                    }
                    pq6Var.k(str2, new id8(str2, rzcVarA, gabVarE, qjcVar, gekVarA));
                } else {
                    rzcVar2 = rzcVar;
                }
                hobVar = new hob(id8VarX, y9bVarV, z3);
            } else {
                kobVar2 = kobVar;
            }
            if (id8VarX == null) {
                y9bVarV = ((ehd) this.i).v(rzcVar.c(), rzcVar.d());
            } else {
                y9bVarV = null;
            }
            if (z3) {
                if (y9bVarV != null) {
                    hqbVarK = null;
                } else {
                    hqbVarK = null;
                }
                if (rzcVar.b() == null) {
                    rzcVar2 = rzcVar;
                    rzcVarA = rzcVar2;
                } else {
                    rzcVar2 = rzcVar;
                    rzcVarA = rzcVar2;
                }
                if (y9bVarV != null) {
                    gabVarE = y9bVarV.e();
                } else {
                    gabVarE = null;
                }
                qjc qjcVar2 = ((k90) this.b).a;
                if (y9bVarV != null) {
                    gekVarA = null;
                } else {
                    gekVarA = null;
                }
                pq6Var.k(str2, new id8(str2, rzcVarA, gabVarE, qjcVar2, gekVarA));
            } else {
                rzcVar2 = rzcVar;
            }
            hobVar = new hob(id8VarX, y9bVarV, z3);
        }
        id8 id8VarA = hobVar.a();
        y9b y9bVarB = hobVar.b();
        boolean zC = hobVar.c();
        if (id8VarA != null && (gabVarE = id8VarA.a()) != null) {
            gabVar = gabVarE;
        } else if (y9bVarB != null) {
            gab gabVarE2 = y9bVarB.e();
            gabVar = gabVarE2;
        } else {
            gabVar = null;
        }
        if (id8VarA != null && (gekVarA = id8VarA.e()) != null) {
            gekVar = gekVarA;
        } else if (y9bVarB == null || (x9bVarC = y9bVarB.c()) == null) {
            gekVar = null;
        } else {
            fek fekVar2 = gek.Companion;
            String strP2 = x9bVarC.p();
            String strN2 = x9bVarC.n();
            fekVar2.getClass();
            gek gekVarA2 = fek.a(strP2, strN2);
            gekVar = gekVarA2;
        }
        rzc rzcVar3 = (id8VarA == null || (rzcVarC = id8VarA.c()) == null) ? rzcVar2 : rzcVarC;
        if (id8VarA == null || (qjcVarB = id8VarA.b()) == null) {
            qjcVarB = ((k90) this.b).a;
        }
        qjc qjcVar3 = qjcVarB;
        if (hjcVar == hjc.PENDING) {
            ujc ujcVar = new ujc(wjc.PaymentPendingError, null);
            ayc.w(ujcVar);
            vt5Var.g(ujcVar, fob.SHOULD_NOT_CONSUME, null);
        } else {
            if (id8VarA == null && !zC) {
                z2 = false;
            }
            e(str, str2, z, rzcVar3, kobVar2, gabVar, gekVar, qjcVar3, z2, gt5Var, vt5Var);
        }
    }

    public final void g(String str, boolean z, Set set, et5 et5Var, gt5 gt5Var, gt5 gt5Var2) {
        int i;
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        aca acaVar = this;
        pq6 pq6Var = (pq6) acaVar.j;
        SharedPreferences sharedPreferences = (SharedPreferences) pq6Var.t;
        Set<String> setKeySet = sharedPreferences.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            str2.getClass();
            if (edg.E0(str2, "local_transaction_metadata_", false)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            String str3 = (String) arrayList.get(i2);
            String string = sharedPreferences.getString(str3, null);
            if (string != null) {
                try {
                    arrayList2.add((id8) ((ha7) pq6Var.u).b(id8.Companion.serializer(), string));
                } catch (o9e e) {
                    Log.e("[Purchases] - ERROR", "Failed to deserialize transaction metadata for key: " + str3, e);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.remove(str3);
                    editorEdit.apply();
                }
            }
            i2 = i3;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (!set.contains(((id8) obj).d())) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            et5Var.b();
            return;
        }
        int size3 = arrayList3.size();
        while (i < size3) {
            int i5 = i + 1;
            id8 id8Var = (id8) arrayList3.get(i);
            String strD = id8Var.d();
            rzc rzcVarC = id8Var.c();
            kob kobVar = kob.UNSYNCED_ACTIVE_PURCHASES;
            gab gabVarA = id8Var.a();
            gek gekVarE = id8Var.e();
            qjc qjcVarB = id8Var.b();
            byte b = 14;
            p9 p9Var = new p9(concurrentLinkedQueue, acaVar, arrayList3, gt5Var, gt5Var2, b);
            acaVar = this;
            acaVar.e(str, strD, z, rzcVarC, kobVar, gabVarA, gekVarE, qjcVarB, true, p9Var, new tg0(concurrentLinkedQueue, acaVar, arrayList3, gt5Var, gt5Var2, b));
            arrayList3 = arrayList3;
            i = i5;
        }
    }

    public final void h(wag wagVar, oag oagVar, zi8 zi8Var, boolean z, String str, kob kobVar, boolean z2, ut5 ut5Var, ut5 ut5Var2) {
        wagVar.getClass();
        kobVar.getClass();
        rzc.Companion.getClass();
        f(str, wagVar.e(), z, qzc.a(wagVar, oagVar, zi8Var, z2), kobVar, wagVar.c(), new mf((Object) this, (Object) wagVar, (Object) kobVar, (Object) ut5Var, (byte) 29), new mi9((Object) this, (Object) wagVar, (Object) kobVar, (Object) str, (Object) ut5Var, (Object) ut5Var2, (byte) 7));
    }

    public final void i(rr9 rr9Var, gca gcaVar) {
        for (rr9 rr9Var2 = rr9Var.w; rr9Var2 != null; rr9Var2 = rr9Var2.w) {
            if (rr9Var2 == ((zba) this.c)) {
                ci7 ci7VarV = ((ci7) this.b).v();
                gcaVar.Q = ci7VarV != null ? (b27) ci7VarV.Y.d : null;
                this.e = gcaVar;
                return;
            } else {
                if ((rr9Var2.u & 2) != 0) {
                    return;
                }
                rr9Var2.s1(gcaVar);
            }
        }
    }

    public final void j() {
        for (rr9 rr9Var = (rr9) this.g; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.p1();
            if (rr9Var.A) {
                l3a l3aVar = hca.a;
                if (!rr9Var.F) {
                    j17.c("autoInvalidateInsertedNode called on unattached node");
                }
                hca.a(rr9Var, -1, 1);
            }
            if (rr9Var.B) {
                hca.c(rr9Var);
            }
            rr9Var.A = false;
            rr9Var.B = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0145 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:36:0x0100  */
    /* JADX WARN: Code duplicated, block: B:39:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0143  */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:77:0x01a3
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void k(int r32, defpackage.p3a r33, defpackage.p3a r34, defpackage.rr9 r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aca.k(int, p3a, p3a, rr9, boolean):void");
    }

    public final void l() {
        th7 th7Var;
        s0b s0bVar;
        ci7 ci7Var = (ci7) this.b;
        gca gcaVar = (b27) this.d;
        for (rr9 rr9Var = ((oxg) this.f).w; rr9Var != null; rr9Var = rr9Var.w) {
            qh7 qh7VarR = rn3.r(rr9Var);
            if (qh7VarR != null) {
                gca gcaVar2 = rr9Var.z;
                if (gcaVar2 != null) {
                    th7Var = (th7) gcaVar2;
                    qh7 qh7Var = th7Var.w0;
                    th7Var.U1(qh7VarR);
                    if (qh7Var != rr9Var && (s0bVar = th7Var.n0) != null) {
                        ((m56) s0bVar).c();
                    }
                } else {
                    th7Var = new th7(ci7Var, qh7VarR);
                    rr9Var.s1(th7Var);
                }
                gcaVar.Q = th7Var;
                th7Var.P = gcaVar;
                gcaVar = th7Var;
            } else {
                rr9Var.s1(gcaVar);
            }
        }
        ci7 ci7VarV = ci7Var.v();
        gcaVar.Q = ci7VarV != null ? (b27) ci7VarV.Y.d : null;
        this.e = gcaVar;
    }

    public final void n(fob fobVar, String str, gt5 gt5Var, et5 et5Var) {
        lb5 lb5Var = (lb5) this.h;
        if (fobVar != fob.SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME || !lb5Var.e()) {
            et5Var.b();
            return;
        }
        byte b = 29;
        lb5Var.a(new sm4(b, gt5Var, this, str), new o69((Object) new qf(et5Var, b), (byte) 21), str);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                rr9 rr9Var = (rr9) this.g;
                oxg oxgVar = (oxg) this.f;
                if (rr9Var == oxgVar) {
                    sb.append("]");
                } else {
                    while (rr9Var != null && rr9Var != oxgVar) {
                        sb.append(String.valueOf(rr9Var));
                        if (rr9Var.x == oxgVar) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            rr9Var = rr9Var.x;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ aca(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
        this.h = obj7;
        this.i = obj8;
        this.j = obj9;
        this.k = obj10;
    }
}
