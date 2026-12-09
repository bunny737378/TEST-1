package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c16 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ c16(w86 w86Var, h16 h16Var, int i) {
        this.q = (byte) 0;
        this.u = w86Var;
        this.v = h16Var;
        this.t = i;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[LOOP:0: B:24:0x0066->B:51:0x00da, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws IOException {
        az3 az3VarC;
        int i;
        boolean z;
        int i2;
        int i3;
        char c = 7;
        int i4 = 0;
        sla slaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.q) {
            case 0:
                w86 w86Var = (w86) this.u;
                h16 h16Var = (h16) this.v;
                int i5 = this.t;
                et5 et5Var = (et5) obj;
                et5Var.getClass();
                i53.A(w86Var.a.h1(), null, null, new g16(h16Var, w86Var, i5, et5Var, (ja3) null), 3);
                return woi.a;
            case 1:
                eji ejiVar = (eji) this.u;
                String str = (String) this.v;
                int i6 = this.t;
                vla vlaVar = (vla) obj;
                vlaVar.getClass();
                ila ilaVar = vlaVar.a().a;
                if (ilaVar != null) {
                    ((p26) ejiVar.e).w(ilaVar);
                }
                gy0 gy0Var = (gy0) ejiVar.f;
                Iterator it = vlaVar.a().b.values().iterator();
                while (it.hasNext()) {
                    ((ila) it.next()).getClass();
                }
                gy0Var.C(mp4.q);
                pla plaVar = (pla) ejiVar.b;
                ola olaVarA = vlaVar.a();
                synchronized (plaVar) {
                    if (i6 != plaVar.h) {
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), "Not caching offerings fetched for a previous user.");
                        }
                    } else {
                        u93 u93Var = plaVar.e;
                        u93Var.b = olaVarA;
                        u93Var.a = new Date();
                        if (str != null) {
                            plaVar.i = str;
                            plaVar.c.a(new cf(plaVar, (byte) 7), lz3.NONE);
                        }
                        plaVar.e.a = new Date();
                        char[] charArray = plaVar.f.q().toCharArray();
                        charArray.getClass();
                        plaVar.g = new String(charArray);
                    }
                }
                dek dekVar = (dek) ejiVar.j;
                ly9 ly9Var = new ly9(ejiVar, slaVar, vlaVar);
                if (dekVar.d) {
                    mfk mfkVar = dekVar.a;
                    gfk gfkVar = (gfk) mfkVar.f.b;
                    mfkVar.c(gfkVar != null ? gfkVar.b : null);
                    if (dekVar.b.c.b == null || !dekVar.a.e()) {
                        synchronized (dekVar.e) {
                            az3VarC = dekVar.f;
                            if (az3VarC == null) {
                                az3VarC = i53.c(dekVar.c, null, new k62(dekVar, objArr2 == true ? 1 : 0, (byte) 16), 3);
                                dekVar.f = az3VarC;
                                az3VarC.W(new b5h(dekVar, az3VarC, (byte) 13));
                            }
                            break;
                        }
                        i53.A(dekVar.c, null, null, new l7j((byte) 4, objArr == true ? 1 : 0, az3VarC, ly9Var), 3);
                    } else {
                        ly9Var.b();
                    }
                } else {
                    se8 se8Var2 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Workflows are disabled for this SDK configuration; skipping paywall config readiness.");
                    }
                    ly9Var.b();
                }
                ((sc4) ejiVar.h).a(new ey(vlaVar, ejiVar, ilaVar, (byte) 5), lz3.NONE);
                return woi.a;
            case 2:
                f0d f0dVar = (f0d) this.u;
                int i7 = this.t;
                l3a l3aVar = (l3a) this.v;
                k13 k13Var = (k13) obj;
                if (f0dVar.e == i7 && e77.i(l3aVar, f0dVar.f) && (k13Var instanceof r13)) {
                    long[] jArr = l3aVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j = jArr[i8];
                            if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8;
                                int i10 = 8 - ((~(i8 - length)) >>> 31);
                                int i11 = i4;
                                while (i11 < i10) {
                                    if ((255 & j) < 128) {
                                        int i12 = (i8 << 3) + i11;
                                        Object obj2 = l3aVar.b[i12];
                                        boolean z2 = l3aVar.c[i12] != i7;
                                        if (z2) {
                                            r13 r13Var = (r13) k13Var;
                                            i = i9;
                                            y3a y3aVar = r13Var.y;
                                            d26.H(y3aVar, obj2, f0dVar);
                                            z = z2;
                                            if (obj2 instanceof m14) {
                                                m14 m14Var = (m14) obj2;
                                                if (!y3aVar.c(m14Var)) {
                                                    d26.I(r13Var.B, m14Var);
                                                }
                                                y3a y3aVar2 = f0dVar.g;
                                                if (y3aVar2 != null) {
                                                    y3aVar2.k(obj2);
                                                }
                                            }
                                        } else {
                                            z = z2;
                                            i = i9;
                                        }
                                        if (z) {
                                            l3aVar.f(i12);
                                        }
                                    } else {
                                        i = i9;
                                    }
                                    j >>= i;
                                    i11++;
                                    i9 = i;
                                }
                                if (i10 == i9) {
                                    if (i8 != length) {
                                        i8++;
                                        c = 7;
                                        i4 = 0;
                                    }
                                }
                            } else if (i8 != length) {
                                i8++;
                                c = 7;
                                i4 = 0;
                            }
                        }
                    }
                }
                return woi.a;
            default:
                woi woiVar = woi.a;
                fqd fqdVar = (fqd) this.u;
                int i13 = this.t;
                lib libVar = (lib) this.v;
                kib kibVar = (kib) obj;
                int iH = fqdVar.G.a.h();
                if (iH < 0) {
                    iH = 0;
                }
                if (iH <= i13) {
                    i13 = iH;
                }
                int i14 = -i13;
                if (fqdVar.H) {
                    i3 = i14;
                    i2 = 0;
                } else {
                    i2 = i14;
                    i3 = 0;
                }
                kibVar.q = true;
                kib.o(kibVar, libVar, i2, i3, null, 12);
                kibVar.q = false;
                return woiVar;
        }
    }

    public /* synthetic */ c16(eji ejiVar, String str, int i, sla slaVar) {
        this.q = (byte) 1;
        this.u = ejiVar;
        this.v = str;
        this.t = i;
    }

    public /* synthetic */ c16(Object obj, int i, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
    }
}
