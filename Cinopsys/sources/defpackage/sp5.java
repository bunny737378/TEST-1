package defpackage;

import android.os.Build;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sp5 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ sp5(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return bjb.j(((Integer) obj).intValue() + 1, ".");
            case 1:
                return ((Character) ql2.K0(ql2.G0(new c52('a', 'z'), ((Integer) obj).intValue() % 26))).charValue() + ".";
            case 2:
                return bjb.j(((Integer) obj).intValue() + 1, ")");
            case 3:
                return ((Character) ql2.K0(ql2.G0(new c52('a', 'z'), ((Integer) obj).intValue() % 26))).charValue() + ")";
            case 4:
                eg egVar = (eg) obj;
                egVar.getClass();
                return egVar.a;
            case 5:
                qw5 qw5Var = (qw5) obj;
                qw5Var.getClass();
                return qw5Var.b;
            case 6:
                uw5 uw5Var = (uw5) obj;
                uw5Var.getClass();
                return Long.valueOf(uw5Var.a);
            case 7:
                String str = (String) obj;
                str.getClass();
                return Long.valueOf(str.length() != 0 ? 350L : 0L);
            case 8:
                q16 q16Var = (q16) obj;
                q16Var.getClass();
                q16Var.c(-55668024606195712L);
                return woiVar;
            case 9:
                z76 z76Var = (z76) obj;
                z76Var.getClass();
                z76Var.a = Build.VERSION.SDK_INT >= 31;
                z76Var.b(20.0f);
                z76Var.c(0.15f);
                z76Var.a(0L);
                z76Var.e = ql2.y1(mp4.q);
                z76Var.f = zsk.t(1.0f, 0.0f, 1.0f);
                z76Var.g = null;
                z76Var.h = null;
                z76Var.i = qt.e;
                return woiVar;
            case 10:
                t3a t3aVar = (t3a) obj;
                long j = 0;
                for (Map.Entry entry : t3aVar.a().entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        qpb qpbVar = (qpb) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strB = bb6.b(System.currentTimeMillis());
                        if (set.contains(strB)) {
                            Object[] objArr = {strB};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                ds.i(bjb.o("duplicate element: ", obj2));
                                return null;
                            }
                            t3aVar.e(qpbVar, Collections.unmodifiableSet(hashSet));
                            j++;
                        } else {
                            t3aVar.d(qpbVar);
                        }
                    }
                }
                qpb qpbVar2 = bb6.c;
                if (j == 0) {
                    t3aVar.d(qpbVar2);
                } else {
                    t3aVar.e(qpbVar2, Long.valueOf(j));
                }
                return null;
            case 11:
                ((l8e) obj).getClass();
                return woiVar;
            case 12:
                ((l8e) obj).getClass();
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Integer.valueOf(((l1i) obj).c.a);
            case 14:
                return ((l1i) obj).w;
            case 15:
                return Integer.valueOf(((hai) obj).c.a);
            case 16:
                return ((hai) obj).w;
            case 17:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                return qh9Var.a;
            case 18:
                qh9 qh9Var2 = (qh9) obj;
                qh9Var2.getClass();
                return qh9Var2.a;
            case 19:
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                return ka4Var.a;
            case 20:
                uj6 uj6Var = (uj6) obj;
                uj6Var.getClass();
                return uj6Var.b;
            case 21:
                qh9 qh9Var3 = (qh9) obj;
                qh9Var3.getClass();
                return qh9Var3.a;
            case 22:
                uj6 uj6Var2 = (uj6) obj;
                uj6Var2.getClass();
                return uj6Var2.a;
            case 23:
                qh9 qh9Var4 = (qh9) obj;
                qh9Var4.getClass();
                return qh9Var4.a;
            case 24:
                return ((qh9) obj).a;
            case 25:
                ((il6) obj).getClass();
                return Boolean.TRUE;
            case 26:
                ol8 ol8Var = (ol8) obj;
                ol8Var.getClass();
                String str2 = (String) ((ml8) ol8Var.a()).get(1);
                String str3 = (String) ((ml8) ol8Var.a()).get(2);
                String str4 = (String) ((ml8) ol8Var.a()).get(3);
                if (str2.length() > 0) {
                    String str5 = (String) wl6.a.get(str2);
                    return str5 == null ? ol8Var.c() : str5;
                }
                if (str3.length() > 0) {
                    String strB2 = wl6.b(10, str3);
                    return strB2 == null ? ol8Var.c() : strB2;
                }
                if (str4.length() <= 0) {
                    return ol8Var.c();
                }
                String strB3 = wl6.b(16, str4);
                return strB3 == null ? ol8Var.c() : strB3;
            case 27:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                ((bp6) zh2Var.b).getClass();
                zh2Var.a(pp6.L, new p72(zh2Var, (ja3) null));
                return woiVar;
            case 28:
                zh2 zh2Var2 = (zh2) obj;
                zh2Var2.getClass();
                uq6 uq6Var = (uq6) zh2Var2.b;
                zh2Var2.a(pp6.L, new wq6(uq6Var.a, uq6Var.b, uq6Var.c, (ja3) null));
                return woiVar;
            default:
                j8e.r((l8e) obj, 0);
                return woiVar;
        }
    }

    public /* synthetic */ sp5(Object obj, byte b) {
        this.q = b;
    }
}
