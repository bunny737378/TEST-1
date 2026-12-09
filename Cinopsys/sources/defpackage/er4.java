package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes2.dex */
public final class er4 implements fr4, x54, ii2, o76, jp6, ana {
    public final /* synthetic */ byte q;

    public /* synthetic */ er4(byte b) {
        this.q = b;
    }

    public static rx4 i(String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        ws4 ws4Var = rx4.A;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            Object next = g2VarE.next();
            if (((rx4) next).q.equals(str)) {
                obj = next;
                break;
            }
        }
        return (rx4) obj;
    }

    public static rx4 j(Integer num) {
        if (num != null && num.intValue() == 1) {
            return rx4.w;
        }
        if (num != null && num.intValue() == 2) {
            return rx4.x;
        }
        if (num == null || num.intValue() != 3) {
            return null;
        }
        return rx4.y;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    public static List l(mx6 mx6Var, z68 z68Var, c18 c18Var, b18 b18Var, boolean z, boolean z2, LinkedHashMap linkedHashMap) {
        z68Var.getClass();
        if (!z) {
            return mx6Var;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = mx6Var.iterator();
        while (true) {
            byte b = 3;
            byte b2 = 2;
            boolean z3 = false;
            z3 = false;
            z3 = false;
            z3 = false;
            z3 = false;
            byte b3 = 1;
            if (!it.hasNext()) {
                int iOrdinal = c18Var.ordinal();
                b18 b18Var2 = b18.q;
                switch (iOrdinal) {
                    case 0:
                        return b18Var == b18Var2 ? ql2.n1(arrayList, new n75((byte) 9)) : ql2.n1(arrayList, new n75((byte) 13));
                    case 1:
                        return b18Var == b18Var2 ? ql2.n1(arrayList, new qc5(z3 ? (byte) 1 : (byte) 0, z2)) : ql2.n1(arrayList, new qc5(b3, z2));
                    case 2:
                        return b18Var == b18Var2 ? ql2.n1(arrayList, new n75((byte) 10)) : ql2.n1(arrayList, new n75((byte) 14));
                    case 3:
                        return b18Var == b18Var2 ? ql2.n1(arrayList, new n75((byte) 11)) : ql2.n1(arrayList, new n75((byte) 15));
                    case 4:
                        return b18Var == b18Var2 ? ql2.n1(arrayList, new n75((byte) 12)) : ql2.n1(arrayList, new n75((byte) 16));
                    case 5:
                        return b18Var == b18Var2 ? ql2.n1(arrayList, new me(linkedHashMap, b2)) : ql2.n1(arrayList, new me(linkedHashMap, b));
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return arrayList;
                    default:
                        qp3.c();
                        return null;
                }
            }
            Object next = it.next();
            pz7 pz7Var = (pz7) next;
            int iOrdinal2 = z68Var.ordinal();
            if (iOrdinal2 == 0) {
                z3 = true;
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 == 3) {
                        z3 = pz7Var.c;
                    } else if (iOrdinal2 != 4) {
                        if (iOrdinal2 != 5) {
                            qp3.c();
                            return null;
                        }
                        if (pz7Var.b == wh9.w) {
                            z3 = true;
                        }
                    } else if (pz7Var.b == wh9.v) {
                        z3 = true;
                    }
                } else if (pz7Var.b == wh9.u && !pz7Var.c) {
                    z3 = true;
                }
            } else if (pz7Var.b == wh9.t) {
                z3 = true;
            }
            if (z3) {
                arrayList.add(next);
            }
        }
    }

    public static List m(List list, deb debVar) {
        list.getClass();
        debVar.getClass();
        if (debVar.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (debVar.contains(Integer.valueOf(((src) obj).d()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1274450513) {
            if (str.equals("finale")) {
                return "season_finale";
            }
            return null;
        }
        if (iHashCode == -759783238) {
            if (str.equals("mid_season")) {
                return "mid_season_finale";
            }
            return null;
        }
        if (iHashCode == 1312628413 && str.equals("standard")) {
            return "standard";
        }
        return null;
    }

    public static String q(Object obj, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sc7 sc7Var = new sc7(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8));
        e66 e66Var = new e66(sc7Var);
        if (z) {
            wp5 wp5Var = wp5.e;
            sc7Var.p(new wp5(wp5Var.a, "  ", wp5Var.c));
        }
        e66Var.c(obj, false);
        e66Var.flush();
        return byteArrayOutputStream.toString("UTF-8");
    }

    @Override // defpackage.o76
    public final boolean b() {
        boolean z;
        synchronized (ya5.a) {
            int i = ya5.c;
            ya5.c = i + 1;
            if (i >= 30 || SystemClock.uptimeMillis() > ya5.d + 30000) {
                ya5.c = 0;
                ya5.d = SystemClock.uptimeMillis();
                String[] list = ya5.b.list();
                if (list == null) {
                    list = new String[0];
                }
                ya5.e = list.length < 800;
            }
            z = ya5.e;
        }
        return z;
    }

    @Override // defpackage.jp6
    public final void c(hp6 hp6Var) {
        hp6Var.a = this;
    }

    @Override // defpackage.fr4
    public final Object d(Provider provider) {
        switch (this.q) {
            case 0:
                return provider == null ? KeyPairGenerator.getInstance("SHA-512") : KeyPairGenerator.getInstance("SHA-512", provider);
            case 1:
                return provider == null ? Mac.getInstance("SHA-512") : Mac.getInstance("SHA-512", provider);
            case 2:
                return provider == null ? MessageDigest.getInstance("SHA-512") : MessageDigest.getInstance("SHA-512", provider);
            default:
                return provider == null ? Signature.getInstance("SHA-512") : Signature.getInstance("SHA-512", provider);
        }
    }

    @Override // defpackage.ii2
    public final o37 e() {
        o37 o37Var = o37.u;
        return rn3.z(System.currentTimeMillis());
    }

    @Override // defpackage.o76
    public final boolean f(wsf wsfVar) {
        s74 s74Var = wsfVar.a;
        if ((s74Var instanceof j74 ? ((j74) s74Var).a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        s74 s74Var2 = wsfVar.b;
        return (s74Var2 instanceof j74 ? ((j74) s74Var2).a : Integer.MAX_VALUE) > 100;
    }

    public final f66 h(InputStream inputStream) {
        return new f66(this, new ec7(new InputStreamReader(inputStream, StandardCharsets.UTF_8)));
    }

    public final void k(hp6 hp6Var) {
        String str = hp6Var.j;
        boolean z = false;
        if (!str.equals("POST")) {
            if (!str.equals("GET") || hp6Var.k.h().length() <= 2048) {
                ((g9a) hp6Var.i).getClass();
                z = !(Arrays.binarySearch(g9a.c, str) >= 0);
            } else {
                z = true;
            }
        }
        if (z) {
            String str2 = hp6Var.j;
            hp6Var.e("POST");
            hp6Var.b.n("X-HTTP-Method-Override", str2);
            if (!str2.equals("GET")) {
                if (hp6Var.h == null) {
                    hp6Var.h = new hp4();
                }
            } else {
                cw5 cw5VarJ = hp6Var.k.clone();
                rsi rsiVar = new rsi(ssi.a);
                rsiVar.c = cw5VarJ;
                hp6Var.h = rsiVar;
                hp6Var.k.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(Context context, int i, la3 la3Var) {
        bh7 bh7Var;
        jj7 jj7VarO;
        if (la3Var instanceof bh7) {
            bh7Var = (bh7) la3Var;
            int i2 = bh7Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bh7Var.z = i2 - Integer.MIN_VALUE;
            } else {
                bh7Var = new bh7(this, la3Var);
            }
        } else {
            bh7Var = new bh7(this, la3Var);
        }
        Object objC = bh7Var.x;
        int i3 = bh7Var.z;
        try {
            if (i3 == 0) {
                d26.N(objC);
                cy5 cy5Var = cy5.a;
                uj7 uj7Var = uj7.b;
                String strW = qsh.w(i);
                bh7Var.v = context;
                bh7Var.w = i;
                bh7Var.z = 1;
                objC = cy5Var.c(context, uj7Var, strW, bh7Var);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = bh7Var.w;
                context = bh7Var.v;
                d26.N(objC);
            }
            jj7VarO = (jj7) objC;
        } catch (rc3 e) {
            Log.e("GlanceAppWidget", "Set of layout structures for App Widget id " + i + " is corrupted", e);
            jj7VarO = jj7.o();
        } catch (IOException e2) {
            Log.e("GlanceAppWidget", "I/O error reading set of layout structures for App Widget id " + i, e2);
            jj7VarO = jj7.o();
        }
        Context context2 = context;
        int i4 = i;
        h67<lj7> h67VarP = jj7VarO.p();
        int iQ = kk8.Q(rl2.t0(h67VarP, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (lj7 lj7Var : h67VarP) {
            linkedHashMap.put(lj7Var.m(), new Integer(lj7Var.n()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        return new ch7(context2, linkedHashMap2, jj7VarO.q(), i4, ql2.C1(linkedHashMap2.values()));
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0231  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9 A[PHI: r3
      0x00e9: PHI (r3v35 int) = (r3v14 int), (r3v39 int) binds: [B:62:0x00e7, B:48:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x025f, code lost:
    
        if (defpackage.cs4.B(((long) r22.getKeyCode()) << 32, 231928233984L) != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0395, code lost:
    
        if (defpackage.cs4.B(r11, -4294967334654705664L) == false) goto L278;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.nd7 o(android.view.KeyEvent r22) {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er4.o(android.view.KeyEvent):nd7");
    }

    @Override // defpackage.ana
    public final int a(int i) {
        return i;
    }

    @Override // defpackage.ana
    public final int g(int i) {
        return i;
    }
}
