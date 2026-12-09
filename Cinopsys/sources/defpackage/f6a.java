package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f6a implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ f6a(mfk mfkVar, String str, byte[] bArr) {
        this.q = (byte) 14;
        this.t = str;
        this.u = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0136 A[LOOP:0: B:44:0x0101->B:54:0x0136, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() {
        int iT0;
        byte b = 3;
        Object[] objArr = 0;
        switch (this.q) {
            case 0:
                lod lodVar = (lod) this.t;
                et5 et5Var = (et5) this.u;
                int size = lodVar.a.size() - lodVar.c.c.size();
                for (int i = 0; i < size; i++) {
                    et5Var.b();
                }
                return woi.a;
            case 1:
                ai2 ai2Var = (ai2) this.t;
                h0d h0dVar = (h0d) this.u;
                if (((vk0) ai2Var.t).get() == 0) {
                    h0dVar.b();
                }
                return woi.a;
            case 2:
                return zsk.i((String) this.t, idg.H, new i9e[0], new pn6((xs4) this.u, (byte) 15));
            case 3:
                return rn3.M((Context) this.t, ((ppb) this.u).a);
            case 4:
                y9e y9eVar = (y9e) this.t;
                Object obj = ((o1d) this.u).q;
                if (obj != null) {
                    return y9eVar.l(((it6) obj).f());
                }
                e77.X("identityManager");
                throw null;
            case 5:
                vkc vkcVar = (vkc) this.t;
                j1d j1dVar = (j1d) this.u;
                woi woiVar = woi.a;
                if (!vkcVar.y.f.u && vkcVar.l0.compareAndSet(false, true)) {
                    xva xvaVar = new xva(vkcVar, j1dVar, (byte) 16);
                    it6 it6Var = vkcVar.w;
                    i2b i2bVar = new i2b(vkcVar, xvaVar, b);
                    it6Var.getClass();
                    i2bVar.j(Boolean.FALSE);
                }
                return woiVar;
            case 6:
                z3a z3aVar = (z3a) this.t;
                r13 r13Var = (r13) this.u;
                Object[] objArr2 = z3aVar.b;
                long[] jArr = z3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    r13Var.B(objArr2[(i2 << 3) + i4]);
                                }
                                j >>= 8;
                            }
                            if (i3 == 8) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                return woi.a;
            case 7:
                ((j1d) this.t).q = ((Boolean) ((et5) this.u).b()).booleanValue();
                return woi.a;
            case 8:
                ((o1d) this.t).q = ((ex) this.u).H.b();
                return woi.a;
            case 9:
                return zsk.i((String) this.t, umb.E, new i9e[0], new urd((vrd) this.u, objArr == true ? 1 : 0));
            case 10:
                String str = (String) this.t;
                return Boolean.valueOf(str != null && e77.i(lpe.a.get(str), (String) this.u));
            case 11:
                ju0 ju0Var = (ju0) this.t;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.u;
                synchronized (jpe.b) {
                    LinkedHashMap linkedHashMap = jpe.c;
                    linkedHashMap.remove(ju0Var);
                    if (linkedHashMap.isEmpty()) {
                        df8.e().a(tbk.a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(jpe.a);
                        jpe.f = null;
                        jpe.d = null;
                        jpe.e = false;
                    }
                    break;
                }
                return woi.a;
            case 12:
                SharedPreferences sharedPreferences = ((Context) this.t).getSharedPreferences((String) this.u, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ArrayList arrayList = (ArrayList) this.t;
                psi psiVar = (psi) this.u;
                String str2 = psiVar.v;
                if (arrayList.isEmpty() || (iT0 = xcg.T0(str2, '/', psiVar.y.q.length() + 3, 4)) == -1) {
                    return "";
                }
                int iW0 = xcg.W0(str2, new char[]{'?', '#'}, iT0, 4);
                return iW0 == -1 ? str2.substring(iT0) : str2.substring(iT0, iW0);
            default:
                return mfk.d((String) this.t, (byte[]) this.u);
        }
    }

    public /* synthetic */ f6a(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
