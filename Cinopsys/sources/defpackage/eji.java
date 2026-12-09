package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class eji {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public final boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public Object k;

    public eji(WorkDatabase_Impl workDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, b0 b0Var) {
        String lowerCase;
        this.b = workDatabase_Impl;
        this.c = linkedHashMap;
        this.d = linkedHashMap2;
        this.a = z;
        this.f = b0Var;
        this.j = new AtomicBoolean(false);
        this.k = new wwh((byte) 18);
        this.e = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ((LinkedHashMap) this.e).put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) ((LinkedHashMap) this.c).get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (((LinkedHashMap) this.e).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.e;
                linkedHashMap3.put(lowerCase4, jk8.R(lowerCase3, linkedHashMap3));
            }
        }
        int length2 = ((String[]) this.g).length;
        bc4 bc4Var = new bc4();
        bc4Var.c = new ReentrantLock();
        bc4Var.d = new long[length2];
        bc4Var.b = new boolean[length2];
        this.h = bc4Var;
        this.i = new bla(((String[]) this.g).length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(anb anbVar, la3 la3Var) {
        oii oiiVar;
        if (la3Var instanceof oii) {
            oiiVar = (oii) la3Var;
            int i = oiiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                oiiVar.y = i - Integer.MIN_VALUE;
            } else {
                oiiVar = new oii(this, la3Var);
            }
        } else {
            oiiVar = new oii(this, la3Var);
        }
        Object objA = oiiVar.w;
        int i2 = oiiVar.y;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objA);
            n4i n4iVar = new n4i((byte) 9);
            oiiVar.v = anbVar;
            oiiVar.y = 1;
            objA = anbVar.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", n4iVar, oiiVar);
            if (objA != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) oiiVar.v;
            d26.N(objA);
            return set;
        }
        anbVar = (anb) oiiVar.v;
        d26.N(objA);
        Set set2 = (Set) objA;
        if (!set2.isEmpty()) {
            oiiVar.v = set2;
            oiiVar.y = 2;
            if (leg.h0(anbVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", oiiVar) == jc3Var) {
                return jc3Var;
            }
        }
        return set2;
    }

    public final void b(JSONObject jSONObject, q66 q66Var, String str, int i, sla slaVar, sla slaVar2) {
        String strL;
        String str2;
        boolean z = str == null;
        gy0 gy0Var = (gy0) this.d;
        pn6 pn6Var = new pn6(this, slaVar, (byte) 18);
        c16 c16Var = new c16(this, str, i, slaVar2);
        try {
            LinkedHashSet linkedHashSetQ = gy0.q(jSONObject);
            if (linkedHashSetQ.isEmpty()) {
                wjc wjcVar = wjc.ConfigurationError;
                k90 k90Var = (k90) gy0Var.u;
                pn6Var.j(new ujc(wjcVar, wj7.z(k90Var.e, k90Var.c)));
            } else {
                ah ahVar = new ah(linkedHashSetQ, gy0Var, jSONObject, q66Var, z, pn6Var, c16Var);
                pn6 pn6Var2 = new pn6(pn6Var, (byte) 16);
                ((vg1) gy0Var.v).o(ntb.SUBS, linkedHashSetQ, new sz((Object) gy0Var, (Object) linkedHashSetQ, (Object) ahVar, (Object) pn6Var2, (byte) 7), new pn6(pn6Var2, (byte) 17));
            }
        } catch (JSONException e) {
            qe8 qe8Var = qe8.RC_ERROR;
            zh zhVar = new zh(qe8Var, e, (byte) 22);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                        str2 = (String) zhVar.b();
                        Log.d(strL, str2);
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                        str2 = (String) zhVar.b();
                        Log.d(strL, str2);
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                        str2 = (String) zhVar.b();
                        Log.d(strL, str2);
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                        str2 = (String) zhVar.b();
                        Log.d(strL, str2);
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    break;
                default:
                    qp3.c();
                    break;
            }
        }
    }

    public final void c(et5 et5Var) {
        if (e77.i(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            et5Var.b();
        } else {
            ((Handler) this.i).post(new qs(et5Var, (byte) 5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01c7 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:51:0x01c0, B:53:0x01c7, B:54:0x01ca), top: B:71:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01ca A[Catch: all -> 0x01e2, TRY_LEAVE, TryCatch #0 {all -> 0x01e2, blocks: (B:51:0x01c0, B:53:0x01c7, B:54:0x01ca), top: B:71:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void d(String str, boolean z, final sla slaVar, final sla slaVar2) throws Throwable {
        String strL;
        String str2;
        pla plaVar;
        vt5 vt5Var;
        jj3 jj3Var;
        v11 v11Var;
        vv0 vv0Var;
        qv0 qv0Var;
        lz3 lz3Var;
        if (this.a) {
            c(new qs7(slaVar2, this, (byte) 8));
            return;
        }
        qe8 qe8Var = qe8.RC_SUCCESS;
        ji1 ji1Var = new ji1(qe8Var, (byte) 1);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i = plaVar.h;
                }
                vv0 vv0Var2 = (vv0) this.c;
                vt5Var = new vt5(i, slaVar, slaVar2, this) { // from class: tla
                    public final /* synthetic */ eji q;
                    public final /* synthetic */ int t;

                    {
                        this.q = this;
                    }

                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        JSONObject jSONObject = (JSONObject) obj;
                        q66 q66Var = (q66) obj2;
                        String str3 = (String) obj3;
                        jSONObject.getClass();
                        q66Var.getClass();
                        str3.getClass();
                        this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                        return woi.a;
                    }
                };
                jj3Var = new jj3(i, slaVar, slaVar2, this);
                kq4 kq4Var = new kq4(str);
                v11Var = new v11(bn1.N(kq4Var.f((3 & 1) == 0)), z);
                vv0Var = vv0Var2;
                qv0Var = new qv0(vv0Var, kq4Var, str, v11Var, (byte) 1);
                synchronized (vv0Var) {
                    try {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        try {
                            vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        } catch (Throwable th) {
                            th = th;
                            vv0Var = vv0Var;
                            Throwable th2 = th;
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i2 = plaVar.h;
                    vv0 vv0Var3 = (vv0) this.c;
                    vt5Var = new vt5(i2, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i2, slaVar, slaVar2, this);
                    kq4 kq4Var2 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var2.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var3;
                    qv0Var = new qv0(vv0Var, kq4Var2, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i3 = plaVar.h;
                    vv0 vv0Var4 = (vv0) this.c;
                    vt5Var = new vt5(i3, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i3, slaVar, slaVar2, this);
                    kq4 kq4Var3 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var3.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var4;
                    qv0Var = new qv0(vv0Var, kq4Var3, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i4 = plaVar.h;
                    vv0 vv0Var5 = (vv0) this.c;
                    vt5Var = new vt5(i4, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i4, slaVar, slaVar2, this);
                    kq4 kq4Var4 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var4.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var5;
                    qv0Var = new qv0(vv0Var, kq4Var4, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i5 = plaVar.h;
                    vv0 vv0Var6 = (vv0) this.c;
                    vt5Var = new vt5(i5, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i5, slaVar, slaVar2, this);
                    kq4 kq4Var5 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var5.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var6;
                    qv0Var = new qv0(vv0Var, kq4Var5, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 6:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i6 = plaVar.h;
                    vv0 vv0Var7 = (vv0) this.c;
                    vt5Var = new vt5(i6, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i6, slaVar, slaVar2, this);
                    kq4 kq4Var6 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var6.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var7;
                    qv0Var = new qv0(vv0Var, kq4Var6, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i7 = plaVar.h;
                    vv0 vv0Var8 = (vv0) this.c;
                    vt5Var = new vt5(i7, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i7, slaVar, slaVar2, this);
                    kq4 kq4Var7 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var7.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var8;
                    qv0Var = new qv0(vv0Var, kq4Var7, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i8 = plaVar.h;
                    vv0 vv0Var9 = (vv0) this.c;
                    vt5Var = new vt5(i8, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i8, slaVar, slaVar2, this);
                    kq4 kq4Var8 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var8.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var9;
                    qv0Var = new qv0(vv0Var, kq4Var8, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i9 = plaVar.h;
                    vv0 vv0Var10 = (vv0) this.c;
                    vt5Var = new vt5(i9, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i9, slaVar, slaVar2, this);
                    kq4 kq4Var9 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var9.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var10;
                    qv0Var = new qv0(vv0Var, kq4Var9, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i10 = plaVar.h;
                    vv0 vv0Var11 = (vv0) this.c;
                    vt5Var = new vt5(i10, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i10, slaVar, slaVar2, this);
                    kq4 kq4Var10 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var10.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var11;
                    qv0Var = new qv0(vv0Var, kq4Var10, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i11 = plaVar.h;
                    vv0 vv0Var12 = (vv0) this.c;
                    vt5Var = new vt5(i11, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i11, slaVar, slaVar2, this);
                    kq4 kq4Var11 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var11.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var12;
                    qv0Var = new qv0(vv0Var, kq4Var11, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 12:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i12 = plaVar.h;
                    vv0 vv0Var13 = (vv0) this.c;
                    vt5Var = new vt5(i12, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i12, slaVar, slaVar2, this);
                    kq4 kq4Var12 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var12.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var13;
                    qv0Var = new qv0(vv0Var, kq4Var12, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i13 = plaVar.h;
                    vv0 vv0Var14 = (vv0) this.c;
                    vt5Var = new vt5(i13, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i13, slaVar, slaVar2, this);
                    kq4 kq4Var13 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var13.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var14;
                    qv0Var = new qv0(vv0Var, kq4Var13, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            case 14:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    final int i14 = plaVar.h;
                    vv0 vv0Var15 = (vv0) this.c;
                    vt5Var = new vt5(i14, slaVar, slaVar2, this) { // from class: tla
                        public final /* synthetic */ eji q;
                        public final /* synthetic */ int t;

                        {
                            this.q = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            JSONObject jSONObject = (JSONObject) obj;
                            q66 q66Var = (q66) obj2;
                            String str3 = (String) obj3;
                            jSONObject.getClass();
                            q66Var.getClass();
                            str3.getClass();
                            this.q.b(jSONObject, q66Var, str3, this.t, null, null);
                            return woi.a;
                        }
                    };
                    jj3Var = new jj3(i14, slaVar, slaVar2, this);
                    kq4 kq4Var14 = new kq4(str);
                    v11Var = new v11(bn1.N(kq4Var14.f((3 & 1) == 0)), z);
                    vv0Var = vv0Var15;
                    qv0Var = new qv0(vv0Var, kq4Var14, str, v11Var, (byte) 1);
                    synchronized (vv0Var) {
                        lz3.Companion.getClass();
                        if (z) {
                            lz3Var = lz3.DEFAULT;
                        } else {
                            lz3Var = lz3.NONE;
                        }
                        vv0Var.a(vv0Var.i, qv0Var, vv0Var.b, v11Var, new k3b(vt5Var, jj3Var), lz3Var);
                        return;
                    }
                }
            default:
                qp3.c();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void e(ujc ujcVar, sla slaVar) {
        String strL;
        String str;
        pla plaVar;
        qe8 qe8Var = ze0.f1(new wjc[]{wjc.ConfigurationError, wjc.UnexpectedBackendResponseError}).contains(ujcVar.q) ? qe8.RC_ERROR : qe8.GOOGLE_ERROR;
        we8 we8Var = new we8(qe8Var, ujcVar, (byte) 1);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) we8Var.b();
                    Log.d(strL, str);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                }
                c(new qs7(slaVar, ujcVar, (byte) 9));
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) we8Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) we8Var.b();
                    Log.d(strL, str);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 6:
                Log.e("[Purchases] - ERROR", (String) we8Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) we8Var.b();
                    Log.d(strL, str);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) we8Var.b();
                    Log.d(strL, str);
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 12:
                Log.e("[Purchases] - ERROR", (String) we8Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                }
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            case 14:
                Log.e("[Purchases] - ERROR", (String) we8Var.b());
                plaVar = (pla) this.b;
                synchronized (plaVar) {
                    plaVar.e.a = null;
                    plaVar.g = null;
                    c(new qs7(slaVar, ujcVar, (byte) 9));
                    return;
                }
            default:
                qp3.c();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object f(la3 la3Var) throws Throwable {
        uii uiiVar;
        pe8 pe8Var;
        Object objQ;
        Throwable th;
        pe8 pe8Var2;
        Object value;
        int[] iArr;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        if (la3Var instanceof uii) {
            uiiVar = (uii) la3Var;
            int i = uiiVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                uiiVar.z = i - Integer.MIN_VALUE;
            } else {
                uiiVar = new uii(this, la3Var);
            }
        } else {
            uiiVar = new uii(this, la3Var);
        }
        Object obj = uiiVar.x;
        int i2 = uiiVar.z;
        ja3 ja3Var = null;
        byte b = 0;
        if (i2 == 0) {
            d26.N(obj);
            pe8Var = workDatabase_Impl.g;
            boolean zF = pe8Var.f();
            tp4 tp4Var = tp4.q;
            if (!zF) {
                return tp4Var;
            }
            try {
                if (!((AtomicBoolean) this.j).compareAndSet(true, false) || !((Boolean) ((et5) this.k).b()).booleanValue()) {
                    pe8Var.H();
                    return tp4Var;
                }
                vii viiVar = new vii(this, ja3Var, b);
                uiiVar.v = this;
                uiiVar.w = pe8Var;
                uiiVar.z = 1;
                objQ = workDatabase_Impl.q(false, viiVar, uiiVar);
                jc3 jc3Var = jc3.q;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            } catch (Throwable th2) {
                pe8 pe8Var3 = pe8Var;
                th = th2;
                pe8Var2 = pe8Var3;
                pe8Var2.H();
                throw th;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pe8Var2 = uiiVar.w;
            eji ejiVar = uiiVar.v;
            try {
                d26.N(obj);
                pe8Var = pe8Var2;
                this = ejiVar;
                objQ = obj;
            } catch (Throwable th3) {
                th = th3;
                pe8Var2.H();
                throw th;
            }
        }
        Set set = (Set) objQ;
        if (!set.isEmpty()) {
            bla blaVar = (bla) this.i;
            set.getClass();
            if (!set.isEmpty()) {
                n5g n5gVar = blaVar.a;
                do {
                    value = n5gVar.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!n5gVar.i(value, iArr));
            }
            ((b0) this.f).j(set);
        }
        pe8Var.H();
        return set;
    }

    public final void g(my5 my5Var, my5 my5Var2) {
        my5Var.getClass();
        my5Var2.getClass();
        if (((AtomicBoolean) this.j).compareAndSet(false, true)) {
            da3 da3Var = ((WorkDatabase_Impl) this.b).a;
            ja3 ja3Var = null;
            if (da3Var != null) {
                i53.A(da3Var, new dc3("Room Invalidation Tracker Refresh"), null, new vt((byte) 27, ja3Var, (Object) this, (Object) my5Var2), 2);
            } else {
                e77.X("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        if (defpackage.leg.h0(r1, r3, r4) != r8) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00dc, code lost:
    
        if (defpackage.leg.h0(r10, r3, r4) == r8) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00de, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00dc -> B:27:0x00df). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.anb r18, int r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eji.h(anb, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0080 -> B:19:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(defpackage.anb r8, int r9, defpackage.la3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.zii
            if (r0 == 0) goto L13
            r0 = r10
            zii r0 = (defpackage.zii) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            zii r0 = new zii
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.A
            int r1 = r0.C
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            byte r7 = r0.z
            int r8 = r0.y
            java.lang.String[] r9 = r0.x
            java.lang.String r1 = r0.w
            anb r3 = r0.v
            defpackage.d26.N(r10)
            r10 = r9
            r9 = r3
            goto L83
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L38:
            defpackage.d26.N(r10)
            java.lang.Object r7 = r7.g
            java.lang.String[] r7 = (java.lang.String[]) r7
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.eji.l
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4c:
            if (r8 >= r7) goto L85
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = defpackage.bjb.h(r5, r4, r3)
            r0.v = r9
            r0.w = r1
            r0.x = r10
            r0.y = r8
            r0.z = r7
            r0.C = r2
            java.lang.Object r3 = defpackage.leg.h0(r9, r3, r0)
            jc3 r4 = defpackage.jc3.q
            if (r3 != r4) goto L83
            return r4
        L83:
            int r8 = r8 + r2
            goto L4c
        L85:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eji.i(anb, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object j(la3 la3Var) throws Throwable {
        bji bjiVar;
        Throwable th;
        pe8 pe8Var;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        if (la3Var instanceof bji) {
            bjiVar = (bji) la3Var;
            int i = bjiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bjiVar.y = i - Integer.MIN_VALUE;
            } else {
                bjiVar = new bji(this, la3Var);
            }
        } else {
            bjiVar = new bji(this, la3Var);
        }
        Object obj = bjiVar.w;
        int i2 = bjiVar.y;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            pe8 pe8Var2 = workDatabase_Impl.g;
            if (pe8Var2.f()) {
                try {
                    vii viiVar = new vii(this, ja3Var, b);
                    bjiVar.v = pe8Var2;
                    bjiVar.y = 1;
                    Object objQ = workDatabase_Impl.q(false, viiVar, bjiVar);
                    jc3 jc3Var = jc3.q;
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                    pe8Var = pe8Var2;
                    pe8Var.H();
                } catch (Throwable th2) {
                    th = th2;
                    pe8Var = pe8Var2;
                    pe8Var.H();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pe8Var = bjiVar.v;
            try {
                d26.N(obj);
                pe8Var.H();
            } catch (Throwable th3) {
                th = th3;
                pe8Var.H();
                throw th;
            }
        }
        return woi.a;
    }

    public eji(pla plaVar, vv0 vv0Var, gy0 gy0Var, p26 p26Var, m64 m64Var, gy0 gy0Var2, vgl vglVar, sc4 sc4Var, boolean z, dek dekVar) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = plaVar;
        this.c = vv0Var;
        this.d = gy0Var;
        this.e = p26Var;
        this.f = gy0Var2;
        this.g = vglVar;
        this.h = sc4Var;
        this.a = z;
        this.i = handler;
        this.j = dekVar;
        this.k = new ola(null, np4.q, null, null);
    }
}
