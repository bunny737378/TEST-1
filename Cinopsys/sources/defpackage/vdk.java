package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class vdk {
    public final bdk a;
    public final Context b;
    public final String c;
    public final pck d;
    public final n33 e;
    public final ssb f;
    public final WorkDatabase g;
    public final gdk h;
    public final f14 i;
    public final ArrayList j;
    public final String k;
    public final w97 l;
    public final ArrayList m;
    public final ArrayList n;

    public vdk(ty2 ty2Var) {
        bdk bdkVar = (bdk) ty2Var.x;
        this.a = bdkVar;
        this.b = (Context) ty2Var.z;
        String str = bdkVar.a;
        this.c = str;
        this.d = (pck) ty2Var.u;
        this.e = (n33) ty2Var.t;
        this.f = (ssb) ty2Var.v;
        WorkDatabase workDatabase = (WorkDatabase) ty2Var.w;
        this.g = workDatabase;
        this.h = workDatabase.w();
        this.i = workDatabase.r();
        ArrayList arrayList = (ArrayList) ty2Var.y;
        this.j = arrayList;
        String str2 = bdkVar.c;
        this.k = tb2.q(tb2.t("Work [ id=", str, ", class=", str2, ", tags={ "), ql2.R0(arrayList, ",", null, null, null, 62), " } ]");
        this.l = ick.i();
        this.m = new ArrayList();
        this.n = new ArrayList();
    }

    public final void a(k78 k78Var) {
        df8.e().f(wdk.a, "Worker result FAILURE for ".concat(this.k));
        if (this.a.c()) {
            c();
        } else {
            f(k78Var);
        }
    }

    public final void b(int i) {
        gdk gdkVar = this.h;
        dck dckVar = dck.q;
        String str = this.c;
        gdkVar.j(dckVar, str);
        gdkVar.i(str, System.currentTimeMillis());
        gdkVar.h(this.a.v, str);
        gdkVar.g(str, -1L);
        gdkVar.k(i, str);
    }

    public final void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        gdk gdkVar = this.h;
        String str = this.c;
        gdkVar.i(str, jCurrentTimeMillis);
        gdkVar.j(dck.q, str);
        ugd ugdVar = gdkVar.a;
        ((Number) bki.P(ugdVar, false, true, new arj(str, (byte) 7))).intValue();
        gdkVar.h(this.a.v, str);
        bki.P(ugdVar, false, true, new arj(str, (byte) 8));
        gdkVar.g(str, -1L);
    }

    public final boolean d(int i) {
        bdk bdkVar = this.a;
        if (e77.i(bdkVar.y, Boolean.TRUE)) {
            String str = wdk.a;
            df8.e().a(str, "Worker " + bdkVar.c + " was interrupted. Backing off.");
            b(i);
            return true;
        }
        gdk gdkVar = this.h;
        String str2 = this.c;
        dck dckVarD = gdkVar.d(str2);
        if (dckVarD == null || dckVarD.a()) {
            String str3 = wdk.a;
            df8.e().a(str3, "Status for " + str2 + " is " + dckVarD + " ; not doing any work");
            return false;
        }
        String str4 = wdk.a;
        df8.e().a(str4, "Status for " + str2 + " is " + dckVarD + "; not doing any work and rescheduling for later execution");
        gdkVar.j(dck.q, str2);
        gdkVar.k(i, str2);
        gdkVar.g(str2, -1L);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final Object e(la3 la3Var) throws Throwable {
        udk udkVar;
        OverwritingInputMerger overwritingInputMerger;
        ln3 ln3VarB;
        n33 n33Var = this.e;
        qt qtVar = n33Var.e;
        bdk bdkVar = this.a;
        String str = bdkVar.c;
        String str2 = bdkVar.d;
        if (la3Var instanceof udk) {
            udkVar = (udk) la3Var;
            int i = udkVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                udkVar.x = i - Integer.MIN_VALUE;
            } else {
                udkVar = new udk(this, la3Var);
            }
        } else {
            udkVar = new udk(this, la3Var);
        }
        Object objT = udkVar.v;
        int i2 = udkVar.x;
        String str3 = this.k;
        try {
            if (i2 == 0) {
                d26.N(objT);
                boolean zC = d26.C();
                String str4 = bdkVar.x;
                if (zC && str4 != null) {
                    d26.h(bdkVar.hashCode(), str4);
                }
                final byte b = 0;
                Callable callable = new Callable(this) { // from class: ndk
                    public final /* synthetic */ vdk b;

                    {
                        this.b = this;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        byte b2 = b;
                        dck dckVar = dck.q;
                        vdk vdkVar = this.b;
                        switch (b2) {
                            case 0:
                                bdk bdkVar2 = vdkVar.a;
                                String str5 = bdkVar2.c;
                                if (bdkVar2.b != dckVar) {
                                    String str6 = wdk.a;
                                    df8.e().a(str6, str5 + " is not in ENQUEUED state. Nothing more to do");
                                    return Boolean.TRUE;
                                }
                                if ((!bdkVar2.c() && (bdkVar2.b != dckVar || bdkVar2.k <= 0)) || System.currentTimeMillis() >= bdkVar2.a()) {
                                    return Boolean.FALSE;
                                }
                                df8.e().a(wdk.a, "Delaying execution for " + str5 + " because it is being executed before schedule.");
                                return Boolean.TRUE;
                            default:
                                gdk gdkVar = vdkVar.h;
                                String str7 = vdkVar.c;
                                boolean z = false;
                                if (gdkVar.d(str7) == dckVar) {
                                    gdkVar.j(dck.t, str7);
                                    ((Number) bki.P(gdkVar.a, false, true, new e60(str7, (byte) 19))).intValue();
                                    gdkVar.k(-256, str7);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                };
                WorkDatabase workDatabase = this.g;
                if (((Boolean) workDatabase.n(callable)).booleanValue()) {
                    return new rdk(true);
                }
                boolean zC2 = bdkVar.c();
                String str5 = this.c;
                if (zC2) {
                    ln3VarB = bdkVar.e;
                } else {
                    str2.getClass();
                    String str6 = i27.a;
                    try {
                        Object objNewInstance = Class.forName(str2).getDeclaredConstructor(null).newInstance(null);
                        objNewInstance.getClass();
                        overwritingInputMerger = (OverwritingInputMerger) objNewInstance;
                    } catch (Exception e) {
                        df8.e().d(i27.a, "Trouble instantiating ".concat(str2), e);
                        overwritingInputMerger = null;
                    }
                    if (overwritingInputMerger == null) {
                        String str7 = wdk.a;
                        df8.e().c(str7, "Could not create Input Merger " + str2);
                        return new rdk(false);
                    }
                    List listN = bn1.N(bdkVar.e);
                    gdk gdkVar = this.h;
                    gdkVar.getClass();
                    str5.getClass();
                    ArrayList arrayListF1 = ql2.f1(listN, (List) bki.P(gdkVar.a, true, false, new e60(str5, (byte) 18)));
                    kn3 kn3Var = new kn3((byte) 0);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int size = arrayListF1.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayListF1.get(i3);
                        i3++;
                        ArrayList arrayList = arrayListF1;
                        Map mapUnmodifiableMap = Collections.unmodifiableMap(((ln3) obj).a);
                        mapUnmodifiableMap.getClass();
                        linkedHashMap.putAll(mapUnmodifiableMap);
                        arrayListF1 = arrayList;
                    }
                    kn3Var.d(linkedHashMap);
                    ln3VarB = kn3Var.b();
                }
                UUID uuidFromString = UUID.fromString(str5);
                int i4 = bdkVar.k;
                Executor executor = n33Var.a;
                ay3 ay3Var = n33Var.b;
                ssb ssbVar = this.f;
                pck pckVar = this.d;
                ack ackVar = new ack(workDatabase, ssbVar, pckVar);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.a = uuidFromString;
                workerParameters.b = ln3VarB;
                workerParameters.c = new HashSet(this.j);
                workerParameters.d = i4;
                workerParameters.e = executor;
                workerParameters.f = ay3Var;
                workerParameters.g = pckVar;
                workerParameters.h = qtVar;
                workerParameters.i = ackVar;
                try {
                    o78 o78VarO = qtVar.o(this.b, str, workerParameters);
                    o78VarO.d = true;
                    yb3 yb3Var = udkVar.t;
                    yb3Var.getClass();
                    wb3 wb3VarR = yb3Var.R(akd.H);
                    wb3VarR.getClass();
                    u97 u97Var = (u97) wb3VarR;
                    u97Var.W(new wl3((Object) o78VarO, zC, str4, (Object) this, (byte) 3));
                    final byte b2 = 1;
                    Object objN = workDatabase.n(new Callable(this) { // from class: ndk
                        public final /* synthetic */ vdk b;

                        {
                            this.b = this;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            byte b3 = b2;
                            dck dckVar = dck.q;
                            vdk vdkVar = this.b;
                            switch (b3) {
                                case 0:
                                    bdk bdkVar2 = vdkVar.a;
                                    String str8 = bdkVar2.c;
                                    if (bdkVar2.b != dckVar) {
                                        String str9 = wdk.a;
                                        df8.e().a(str9, str8 + " is not in ENQUEUED state. Nothing more to do");
                                        return Boolean.TRUE;
                                    }
                                    if ((!bdkVar2.c() && (bdkVar2.b != dckVar || bdkVar2.k <= 0)) || System.currentTimeMillis() >= bdkVar2.a()) {
                                        return Boolean.FALSE;
                                    }
                                    df8.e().a(wdk.a, "Delaying execution for " + str8 + " because it is being executed before schedule.");
                                    return Boolean.TRUE;
                                default:
                                    gdk gdkVar2 = vdkVar.h;
                                    String str10 = vdkVar.c;
                                    boolean z = false;
                                    if (gdkVar2.d(str10) == dckVar) {
                                        gdkVar2.j(dck.t, str10);
                                        ((Number) bki.P(gdkVar2.a, false, true, new e60(str10, (byte) 19))).intValue();
                                        gdkVar2.k(-256, str10);
                                        z = true;
                                    }
                                    return Boolean.valueOf(z);
                            }
                        }
                    });
                    objN.getClass();
                    if (!((Boolean) objN).booleanValue()) {
                        return new rdk(true);
                    }
                    if (u97Var.isCancelled()) {
                        return new rdk(true);
                    }
                    vjd vjdVar = pckVar.e;
                    vjdVar.getClass();
                    ac3 ac3VarW = e77.w(vjdVar);
                    ij0 ij0Var = new ij0(this, o78VarO, ackVar, null, (byte) 11);
                    udkVar.x = 1;
                    objT = i53.T(ac3VarW, ij0Var, udkVar);
                    jc3 jc3Var = jc3.q;
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } catch (Throwable unused) {
                    String str8 = wdk.a;
                    df8.e().c(str8, "Could not create Worker " + str);
                    return new rdk(false);
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            n78 n78Var = (n78) objT;
            n78Var.getClass();
            return new pdk(n78Var);
        } catch (CancellationException e2) {
            String str9 = wdk.a;
            df8 df8VarE = df8.e();
            String strConcat = str3.concat(" was cancelled");
            if (df8VarE.a <= 4) {
                Log.i(str9, strConcat, e2);
            }
            throw e2;
        } catch (Throwable th) {
            df8.e().d(wdk.a, str3.concat(" failed because it threw an exception/error"), th);
            return new odk(th);
        }
    }

    public final void f(n78 n78Var) {
        String str = this.c;
        ArrayList arrayListR = bn1.R(str);
        arrayListR.addAll(yy1.c0(this.i, str));
        int size = arrayListR.size();
        int i = 0;
        while (true) {
            gdk gdkVar = this.h;
            if (i >= size) {
                ln3 ln3VarB = ((k78) n78Var).b();
                ln3VarB.getClass();
                gdkVar.h(this.a.v, str);
                bki.P(gdkVar.a, false, true, new i2b(ln3VarB, str, (byte) 24));
                return;
            }
            Object obj = arrayListR.get(i);
            i++;
            String str2 = (String) obj;
            if (gdkVar.d(str2) != dck.x) {
                gdkVar.j(dck.v, str2);
                if (!str2.equals(str)) {
                    this.n.add(str2);
                }
            }
        }
    }
}
