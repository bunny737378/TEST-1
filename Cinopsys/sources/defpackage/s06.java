package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class s06 {
    public static final iz5 a = new iz5(1.0f, false, true);
    public static final ja3[] b = new ja3[0];
    public static final xw2 c = new xw2((byte) 3);
    public static final ggd d = new ggd();
    public static final a85 e;
    public static final a85 f;
    public static final a85 g;
    public static final a85[] h;

    static {
        a85 a85Var = new a85("auth_blockstore", 3L);
        a85 a85Var2 = new a85("blockstore_data_transfer", 1L);
        a85 a85Var3 = new a85("blockstore_notify_app_restore", 1L);
        a85 a85Var4 = new a85("blockstore_store_bytes_with_options", 2L);
        e = a85Var4;
        a85 a85Var5 = new a85("blockstore_is_end_to_end_encryption_available", 1L);
        a85 a85Var6 = new a85("blockstore_enable_cloud_backup", 1L);
        f = a85Var6;
        a85 a85Var7 = new a85("blockstore_delete_bytes", 2L);
        a85 a85Var8 = new a85("blockstore_retrieve_bytes_with_options", 3L);
        g = a85Var8;
        h = new a85[]{a85Var, a85Var2, a85Var3, a85Var4, a85Var5, a85Var6, a85Var7, a85Var8, new a85("auth_clear_restore_credential", 1L), new a85("auth_create_restore_credential", 1L), new a85("auth_get_restore_credential", 1L)};
    }

    public static int[] B(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iI0);
        return iArrCreateIntArray;
    }

    public static Parcelable C(Parcel parcel, int i, Parcelable.Creator creator) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iI0);
        return parcelable;
    }

    public static String E(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iI0);
        return string;
    }

    public static ArrayList F(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iI0);
        return arrayListCreateStringArrayList;
    }

    public static Object[] G(Parcel parcel, int i, Parcelable.Creator creator) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iI0);
        return objArrCreateTypedArray;
    }

    public static ArrayList H(Parcel parcel, int i, Parcelable.Creator creator) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iI0);
        return arrayListCreateTypedArrayList;
    }

    public static final v5a I(final v5a v5aVar, final List list, final Set set, final Set set2, uu5 uu5Var, int i) {
        uu5Var.i0(-1239021605);
        final e4a e4aVarN = tl8.N(list, uu5Var);
        final Object obj = v5aVar.b;
        uu5Var.f0(-993800456, obj);
        v5a v5aVar2 = new v5a(v5aVar, ul8.N(-1349345695, new vt5() { // from class: mv3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
            @Override // defpackage.vt5
            public final Object g(Object obj2, Object obj3, Object obj4) {
                ?? Y1;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Set set3 = set2;
                    boolean zI = uu5Var2.i(set3);
                    Object obj5 = obj;
                    boolean zI2 = zI | uu5Var2.i(obj5);
                    Set set4 = set;
                    boolean zI3 = zI2 | uu5Var2.i(set4);
                    e4a e4aVar = e4aVarN;
                    boolean zG = zI3 | uu5Var2.g(e4aVar);
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        sz szVar = new sz((Object) set3, obj5, (Object) set4, (Object) e4aVar, (byte) 2);
                        uu5Var2.t0(szVar);
                        objT = szVar;
                    }
                    jn4.c(obj5, (gt5) objT, uu5Var2);
                    uu5Var2.i0(358947325);
                    List list2 = list;
                    if (list2 instanceof RandomAccess) {
                        z3a z3aVar = new z3a(list2.size());
                        Y1 = new ArrayList(list2.size());
                        int size = list2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            Object obj6 = list2.get(i2);
                            if (z3aVar.a(obj6)) {
                                Y1.add(obj6);
                            }
                        }
                    } else {
                        Y1 = ql2.y1(ql2.C1(list2));
                    }
                    boolean zIsEmpty = Y1.isEmpty();
                    v5a v5aVar3 = v5aVar;
                    if (!zIsEmpty) {
                        ListIterator listIterator = Y1.listIterator(Y1.size());
                        while (listIterator.hasPrevious()) {
                            v5aVar3 = new v5a(v5aVar3, ul8.N(-330823412, new n20((w5a) listIterator.previous(), v5aVar3, (byte) 5), uu5Var2));
                        }
                    }
                    uu5Var2.r(false);
                    v5aVar3.a(0, uu5Var2);
                } else {
                    uu5Var2.b0();
                }
                return woi.a;
            }
        }, uu5Var));
        uu5Var.r(false);
        uu5Var.r(false);
        return v5aVar2;
    }

    public static final void J(ei7 ei7Var) throws Exception {
        try {
            ei7Var.a();
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            if (!xcg.K0(message, "mViewFlags", false) && !xcg.K0(message, "LayoutNode", false)) {
                throw e2;
            }
        }
    }

    public static final double K(float f2, float f3, float f4) {
        double d2 = f2;
        double d3 = ((double) f3) + ((double) f4);
        if (d3 > d2) {
            return d2 / d3;
        }
        return 1.0d;
    }

    public static final void L(sg5 sg5Var) {
        if (sg5Var instanceof k8h) {
            throw ((k8h) sg5Var).q;
        }
    }

    public static void M(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new wjd(bjb.s(new StringBuilder(String.valueOf(i).length() + 26), "Overread allowed size end=", i), parcel);
        }
    }

    public static to5 N(to5[] to5VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        to5 to5Var = null;
        int i3 = Integer.MAX_VALUE;
        for (to5 to5Var2 : to5VarArr) {
            int iAbs = (Math.abs(nsh.k(to5Var2) - i2) << 1) + (nsh.o(to5Var2) == z ? 0 : 1);
            if (to5Var == null || i3 > iAbs) {
                to5Var = to5Var2;
                i3 = iAbs;
            }
        }
        return to5Var;
    }

    public static final ol8 O(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new ol8(matcher, charSequence);
        }
        return null;
    }

    public static final float P(float f2, float f3) {
        return Math.abs(f2) <= Float.MAX_VALUE ? f2 : f3;
    }

    public static final float Q(float f2) {
        if (Math.abs(f2) <= Float.MAX_VALUE) {
            return f2;
        }
        return 0.0f;
    }

    public static fwi R(byte[] bArr) {
        if (bArr.length == 16) {
            long jH = bn1.H(0, bArr);
            long jH2 = bn1.H(8, bArr);
            return (jH == 0 && jH2 == 0) ? fwi.u : new fwi(jH, jH2);
        }
        throw new IllegalArgumentException(("Expected exactly 16 bytes, but was " + ze0.V0(bArr, null, null, 49) + " of size " + bArr.length).toString());
    }

    public static final q66 S(v66 v66Var) {
        v66Var.getClass();
        boolean z = v66Var.g;
        boolean z2 = v66Var.f;
        if (z2 && z) {
            Log.e("[Purchases] - ERROR", "Request to fallback URL was handled by load shedder, which should never happen. Defaulting to fallback source.");
        }
        if (z) {
            return q66.FALLBACK;
        }
        return z2 ? q66.LOAD_SHEDDER : q66.MAIN;
    }

    public static final boolean T(float f2, long j) {
        return f2 > 0.0f || wl2.d(j) > 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Y(k8h k8hVar, vt5 vt5Var, Throwable th, la3 la3Var) {
        gh5 gh5Var;
        if (la3Var instanceof gh5) {
            gh5Var = (gh5) la3Var;
            int i = gh5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gh5Var.x = i - Integer.MIN_VALUE;
            } else {
                gh5Var = new gh5(la3Var);
            }
        } else {
            gh5Var = new gh5(la3Var);
        }
        Object obj = gh5Var.w;
        int i2 = gh5Var.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                gh5Var.v = th;
                gh5Var.x = 1;
                Object objG = vt5Var.g(k8hVar, th, gh5Var);
                Object obj2 = jc3.q;
                if (objG == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = gh5Var.v;
                d26.N(obj);
            }
            return woi.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                gq4.G(th2, th);
            }
            throw th2;
        }
    }

    public static final boolean Z(long j) {
        int i = (int) (j >> 32);
        if (Math.abs(Float.intBitsToFloat(i)) > Float.MAX_VALUE) {
            return false;
        }
        int i2 = (int) (j & 4294967295L);
        return Math.abs(Float.intBitsToFloat(i2)) <= Float.MAX_VALUE && Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f;
    }

    public static final void a(final nj0 nj0Var, final String str, final sr9 sr9Var, final gt5 gt5Var, final wrf wrfVar, final rg1 rg1Var, final u73 u73Var, final boolean z, uu5 uu5Var, final int i, final int i2) {
        int i3;
        gt5 gt5Var2;
        wrf wrfVar2;
        rg1 rg1Var2;
        int i4;
        kv6 kv6Var;
        uu5Var.k0(1236588022);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(nj0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            gt5Var2 = gt5Var;
            i3 |= uu5Var.i(gt5Var2) ? 2048 : 1024;
        } else {
            gt5Var2 = gt5Var;
        }
        if ((i & 24576) == 0) {
            wrfVar2 = wrfVar;
            i3 |= uu5Var.i(wrfVar2) ? 16384 : 8192;
        } else {
            wrfVar2 = wrfVar;
        }
        if ((196608 & i) == 0) {
            rg1Var2 = rg1Var;
            i3 |= uu5Var.g(rg1Var2) ? 131072 : 65536;
        } else {
            rg1Var2 = rg1Var;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var.g(u73Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var.d(1.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= uu5Var.g(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= uu5Var.e(1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.h(z) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (uu5Var.Y(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            Object obj = nj0Var.a;
            int i5 = awi.b;
            uu5Var.i0(-329318062);
            boolean z2 = obj instanceof kv6;
            Object obj2 = a13.a;
            if (z2) {
                uu5Var.i0(-1008942344);
                kv6Var = (kv6) obj;
                if (kv6Var.q.d != null) {
                    uu5Var.i0(-1008902292);
                    uu5Var.r(false);
                    uu5Var.r(false);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1008854118);
                    ytf ytfVarB = awi.b(u73Var, uu5Var);
                    boolean zG = uu5Var.g(obj) | uu5Var.g(ytfVarB);
                    Object objT = uu5Var.T();
                    if (zG || objT == obj2) {
                        hv6 hv6VarA = kv6.a(kv6Var);
                        hv6VarA.j = ytfVarB;
                        objT = hv6VarA.a();
                        uu5Var.t0(objT);
                    }
                    kv6Var = (kv6) objT;
                    lra.x(uu5Var, false, false, false);
                }
            } else {
                uu5Var.i0(-1008595950);
                Context context = (Context) uu5Var.k(st.b);
                ytf ytfVarB2 = awi.b(u73Var, uu5Var);
                boolean zG2 = uu5Var.g(context) | uu5Var.g(obj) | uu5Var.g(ytfVarB2);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == obj2) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = obj;
                    hv6Var.j = ytfVarB2;
                    objT2 = hv6Var.a();
                    uu5Var.t0(objT2);
                }
                kv6Var = (kv6) objT2;
                uu5Var.r(false);
                uu5Var.r(false);
            }
            awi.f(kv6Var);
            sr9 sr9VarK = sr9Var.K(new p73(kv6Var, nj0Var.c, nj0Var.b, gt5Var2, wrfVar2, rg1Var2, u73Var, z, awi.a(uu5Var), str));
            sn1 sn1Var = sn1.f;
            int iHashCode = Long.hashCode(uu5Var.U);
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            scb scbVarM = uu5Var.m();
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, sn1Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: aj0
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    s06.a(nj0Var, str, sr9Var, gt5Var, wrfVar, rg1Var, u73Var, z, (uu5) obj3, nal.K(i | 1), nal.K(i2));
                    return woi.a;
                }
            };
        }
    }

    public static final boolean a0(mb3 mb3Var) {
        float f2 = mb3Var.d;
        float f3 = mb3Var.c;
        float f4 = mb3Var.b;
        float f5 = mb3Var.a;
        return Math.abs(f5) <= Float.MAX_VALUE && f5 >= 0.0f && Math.abs(f4) <= Float.MAX_VALUE && f4 >= 0.0f && Math.abs(f3) <= Float.MAX_VALUE && f3 >= 0.0f && Math.abs(f2) <= Float.MAX_VALUE && f2 >= 0.0f;
    }

    public static final void b(ArrayList arrayList, List list, Set set, Set set2, uu5 uu5Var, int i) {
        uu5Var.k0(-720826424);
        int i2 = (i & 6) == 0 ? (uu5Var.i(arrayList) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(set) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(set2) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            e4a e4aVarN = tl8.N(arrayList, uu5Var);
            e4a e4aVarN2 = tl8.N(list, uu5Var);
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = ((v5a) arrayList.get(i3)).b;
                set.add(obj);
                List listY1 = ql2.y1(arrayList);
                boolean zG = uu5Var.g(e4aVarN) | uu5Var.i(obj) | uu5Var.i(set) | uu5Var.i(set2) | uu5Var.g(e4aVarN2);
                Object objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    Object ahVar = new ah(obj, set, set2, e4aVarN, e4aVarN2);
                    uu5Var.t0(ahVar);
                    objT = ahVar;
                }
                jn4.d(obj, listY1, (gt5) objT, uu5Var);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nv3((byte) 0, i, arrayList, list, set, set2);
        }
    }

    public static final boolean b0(p06 p06Var) {
        return wl2.d(p06Var.h) == 1.0f;
    }

    public static final wsf c(int i, int i2) {
        j74.a(i);
        j74 j74Var = new j74(i);
        j74.a(i2);
        return new wsf(j74Var, new j74(i2));
    }

    public static final sr9 c0(zl7 zl7Var, p26 p26Var, dsa dsaVar) {
        return new vl7(zl7Var, p26Var, dsaVar);
    }

    public static qpb d(wv0 wv0Var) {
        return new qpb(bjb.p("accent_theme_", wv0Var.name()));
    }

    public static nl9 d0(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        vgl vglVar = new vgl(byteBufferDuplicate);
        ByteBuffer byteBuffer = (ByteBuffer) vglVar.t;
        int i = 4;
        vglVar.u(4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            w46.k("Cannot read metadata.");
            return null;
        }
        vglVar.u(6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            vglVar.u(i);
            j = ((long) byteBuffer.getInt()) & 4294967295L;
            vglVar.u(i);
            if (1835365473 == i4) {
                break;
            }
            i3++;
            i = 4;
        }
        if (j != -1) {
            vglVar.u((int) (j - ((long) byteBufferDuplicate.position())));
            vglVar.u(12);
            long j2 = ((long) byteBuffer.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j2; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBuffer.getInt()) & 4294967295L;
                byteBuffer.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    nl9 nl9Var = new nl9();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    nl9Var.v = byteBufferDuplicate;
                    nl9Var.q = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    nl9Var.t = i7;
                    nl9Var.u = ((ByteBuffer) nl9Var.v).getShort(i7);
                    return nl9Var;
                }
            }
        }
        w46.k("Cannot read metadata.");
        return null;
    }

    public static final i06 e(p06 p06Var, float f2) {
        jy5 jy5Var = p06Var.a;
        long j = jy5Var.a;
        long j2 = jy5Var.b;
        long j3 = jy5Var.c;
        float f3 = p06Var.z;
        float f4 = p06Var.b;
        float f5 = p06Var.c;
        float f6 = p06Var.m;
        float f7 = p06Var.t;
        float f8 = p06Var.o;
        float f9 = p06Var.j;
        mb3 mb3Var = p06Var.x;
        float f10 = p06Var.B;
        float fMin = Math.min(f10 >= 0.0f ? f10 : f6, Math.max(f9 * 2.0f, f3 * 20.0f));
        float f11 = fMin < 0.0f ? 0.0f : fMin;
        float fT = zsk.t(Math.abs(p06Var.t * p06Var.b) / Math.max(p06Var.z, 1.0f), 0.0f, 1.0f);
        float f12 = ((((6.0f * fT) - 15.0f) * fT) + 10.0f) * fT * fT * fT;
        i06 i06Var = new i06(j, j2, j3, f3, f4, f5, f6, f7, f8, f9, mb3Var, f11, f2, f12, f10);
        if (f4 <= 0.0f || f7 <= 0.0f || f11 <= 0.0f || f2 * f12 <= 0.003921569f) {
            return null;
        }
        return i06Var;
    }

    public static boolean e0(Parcel parcel, int i) {
        y0(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static final m07 f(o07 o07Var, float f2, float f3, l07 l07Var, uu5 uu5Var, int i, int i2) {
        return g(o07Var, Float.valueOf(f2), Float.valueOf(f3), ick.i, l07Var, (i2 & 8) != 0 ? "FloatAnimation" : "shimmerTranslate", uu5Var, 33208 | ((i << 3) & 458752));
    }

    public static IBinder f0(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iI0);
        return strongBinder;
    }

    public static final m07 g(o07 o07Var, Object obj, Object obj2, zji zjiVar, l07 l07Var, String str, uu5 uu5Var, int i) {
        o07 o07Var2;
        Object obj3;
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            o07Var2 = o07Var;
            m07 m07Var = new m07(o07Var2, obj, obj2, zjiVar, l07Var);
            obj3 = obj2;
            uu5Var.t0(m07Var);
            objT = m07Var;
        } else {
            o07Var2 = o07Var;
            obj3 = obj2;
        }
        m07 m07Var2 = (m07) objT;
        boolean z = true;
        boolean z2 = (((i & 112) ^ 48) > 32 && uu5Var.i(obj)) || (i & 48) == 32;
        if ((((i & 896) ^ 384) <= 256 || !uu5Var.i(obj3)) && (i & 384) != 256) {
            z = false;
        }
        boolean zI = z2 | z | uu5Var.i(l07Var);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == jy1Var) {
            pu5 pu5Var = new pu5(obj, m07Var2, obj3, l07Var, (byte) 1);
            uu5Var.t0(pu5Var);
            objT2 = pu5Var;
        }
        jn4.p((et5) objT2, uu5Var);
        boolean zI2 = uu5Var.i(o07Var2);
        Object objT3 = uu5Var.T();
        if (zI2 || objT3 == jy1Var) {
            objT3 = new ju0((Object) o07Var2, (Object) m07Var2, (byte) 18);
            uu5Var.t0(objT3);
        }
        jn4.c(m07Var2, (gt5) objT3, uu5Var);
        return m07Var2;
    }

    public static int g0(Parcel parcel, int i) {
        y0(parcel, i, 4);
        return parcel.readInt();
    }

    public static long h0(Parcel parcel, int i) {
        y0(parcel, i, 8);
        return parcel.readLong();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    public static final hy5 i(p06 p06Var) {
        float fT;
        long j;
        float f2;
        s7e s7eVar;
        float f3;
        s7e s7eVar2;
        long jL = d26.L(p06Var.a.a);
        char c2 = ' ';
        int i = (int) (jL >> 32);
        if (i < 1) {
            i = 1;
        }
        int i2 = (int) (jL & 4294967295L);
        if (i2 < 1) {
            i2 = 1;
        }
        float f4 = p06Var.k;
        float f5 = p06Var.l;
        if (i <= 0 || i2 <= 0) {
            ds.i("Failed requirement.");
            return null;
        }
        Float fValueOf = Float.valueOf(f4);
        if (Math.abs(f4) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        float fT2 = fValueOf != null ? zsk.t(fValueOf.floatValue(), 0.0f, 256.0f) : 0.0f;
        if (fT2 == f4) {
            Float fValueOf2 = Math.abs(f5) <= Float.MAX_VALUE ? Float.valueOf(f5) : null;
            if (fValueOf2 != null) {
                fT = fValueOf2.floatValue();
                if (fT < 0.0f) {
                    fT = 0.0f;
                }
            } else {
                fT = 0.0f;
            }
        } else {
            fT = (0.57735f * fT2) + (zsk.t(fT2, 0.0f, 1.0f) * 0.5f);
        }
        boolean z = fT2 > 4.0f;
        mp4 mp4Var = mp4.q;
        if (z) {
            c2 = ' ';
            s7eVar2 = new s7e(1.0f, mp4Var);
            j = 4294967295L;
            f2 = fT2;
            f3 = 1.0f;
        } else {
            if (Math.abs(fT) > Float.MAX_VALUE || fT <= 0.0f) {
                j = 4294967295L;
                f2 = fT2;
                f3 = 1.0f;
                s7eVar = new s7e(1.0f, mp4Var);
            } else if (fT <= 0.5f) {
                float f6 = fT * fT;
                j = 4294967295L;
                s7eVar = new s7e(1.0f - f6, bn1.N(new r7e(1.0f, f6 * 0.5f)));
                f2 = fT2;
                f3 = 1.0f;
            } else {
                int iCeil = (int) Math.ceil(3.0f * fT);
                if (iCeil < 1) {
                    iCeil = 1;
                }
                int iMax = Math.max(2, (int) Math.ceil(((double) iCeil) / 20.0d));
                double d2 = fT;
                double d3 = 0.0d / d2;
                double dExp = Math.exp(d3 * (-0.5d) * d3);
                pw7 pw7VarW = bn1.w();
                j = 4294967295L;
                int i3 = 1;
                while (i3 <= iCeil) {
                    int iMin = Math.min((i3 + iMax) - 1, iCeil);
                    int i4 = (iMin - i3) + 1;
                    int iMin2 = Math.min(i4, 8);
                    int i5 = iMax;
                    double d4 = i4;
                    float f7 = fT2;
                    double d5 = d4 / ((double) iMin2);
                    double d6 = d2;
                    double d7 = 0.0d;
                    double d8 = 0.0d;
                    int i6 = 0;
                    while (i6 < iMin2) {
                        double d9 = d5;
                        double d10 = ((((double) i6) + 0.5d) * d9) + (((double) i3) - 0.5d);
                        double d11 = d10 / d6;
                        double dExp2 = Math.exp(d11 * (-0.5d) * d11) * d9;
                        d7 += dExp2;
                        d8 = (d10 * dExp2) + d8;
                        i6++;
                        d5 = d9;
                    }
                    pw7VarW.add(new r7e((float) (d8 / d7), (float) d7));
                    i3 = iMin + 1;
                    fT2 = f7;
                    iMax = i5;
                    d2 = d6;
                }
                f2 = fT2;
                pw7 pw7VarN = bn1.n(pw7VarW);
                ListIterator listIterator = pw7VarN.listIterator(0);
                double dC = 0.0d;
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        break;
                    }
                    dC += (double) ((r7e) ow7Var.next()).c();
                }
                double d12 = 2.0d;
                double d13 = (dC * 2.0d) + dExp;
                float f8 = (float) (dExp / d13);
                ArrayList arrayList = new ArrayList(rl2.t0(pw7VarN, 10));
                ListIterator listIterator2 = pw7VarN.listIterator(0);
                while (true) {
                    ow7 ow7Var2 = (ow7) listIterator2;
                    if (!ow7Var2.hasNext()) {
                        break;
                    }
                    r7e r7eVar = (r7e) ow7Var2.next();
                    arrayList.add(r7e.a(r7eVar, 0.0f, (float) (((double) r7eVar.c()) / d13), 1));
                    d12 = d12;
                }
                double d14 = d12;
                s7eVar = new s7e(f8, arrayList);
                if (fT <= 2.0f) {
                    int size = arrayList.size();
                    double dC2 = 0.0d;
                    for (int i7 = 0; i7 < size; i7++) {
                        r7e r7eVar2 = (r7e) arrayList.get(i7);
                        dC2 += ((double) r7eVar2.c()) * d14 * ((double) r7eVar2.b()) * ((double) r7eVar2.b());
                    }
                    float fSqrt = fT / ((float) Math.sqrt((float) dC2));
                    List<r7e> list = s7eVar.b;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                    for (r7e r7eVar3 : list) {
                        arrayList2.add(r7e.a(r7eVar3, r7eVar3.b() * fSqrt, 0.0f, 2));
                    }
                    s7eVar = new s7e(s7eVar.a, arrayList2);
                }
                f3 = 1.0f;
            }
            s7eVar2 = s7eVar;
        }
        return new hy5(new t7e((((long) i) << c2) | (((long) i2) & j), f2, fT, z, s7eVar2, s7eVar2), 0L, 0L, f3, b0(p06Var));
    }

    public static int i0(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static final Double j(double d2) {
        return new Double(d2);
    }

    public static final ArrayList j0(List list, List list2, uu5 uu5Var, int i) {
        List list3;
        uu5 uu5Var2;
        ArrayList arrayList;
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new LinkedHashSet();
            uu5Var.t0(objT);
        }
        Set set = (Set) objT;
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            objT2 = new LinkedHashSet();
            uu5Var.t0(objT2);
        }
        Set set2 = (Set) objT2;
        uu5Var.i0(110758886);
        if (list instanceof RandomAccess) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                List list4 = list2;
                arrayList.add(I((v5a) list.get(i2), list4, set, set2, uu5Var, i & 112));
                i2++;
                list2 = list4;
            }
            list3 = list2;
            uu5Var2 = uu5Var;
        } else {
            list3 = list2;
            uu5Var2 = uu5Var;
            arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(I((v5a) it.next(), list3, set, set2, uu5Var2, i & 112));
            }
        }
        ArrayList arrayList2 = arrayList;
        uu5Var2.r(false);
        b(arrayList2, list3, set, set2, uu5Var2, i & 112);
        return arrayList2;
    }

    public static final Integer k(int i) {
        return new Integer(i);
    }

    public static final o07 k0(int i, uu5 uu5Var, String str) {
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new o07();
            uu5Var.t0(objT);
        }
        o07 o07Var = (o07) objT;
        o07Var.a(0, uu5Var);
        return o07Var;
    }

    public static final Long l(long j) {
        return new Long(j);
    }

    public static final long l0(float f2, float f3, long j) {
        float fIntBitsToFloat = (f2 + 1.0f) * Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = (f3 + 1.0f) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static final w06 m(long j, boolean z, long j2, boolean z2) {
        pw7 pw7VarW = bn1.w();
        if (z) {
            pw7VarW.add(new u06(v06.A, j));
        }
        if (z2 && ((int) (j2 >> 32)) > 0 && ((int) (4294967295L & j2)) > 0) {
            pw7VarW.add(new u06(v06.F, j2));
        }
        return new w06(bn1.n(pw7VarW), true);
    }

    public static final sad m0(az5 az5Var, float f2) {
        az5Var.getClass();
        return new sad(f2, zsk.t(P(az5Var.b, 0.0f), 0.0f, 1.0f), zsk.t(P(az5Var.c, 1.0f), 0.0f, 2.0f), zsk.t(P(az5Var.d, 0.0f), -1.0f, 1.0f), az5Var.a);
    }

    public static final w06 n(long j, boolean z, long j2, boolean z2, a57 a57Var) {
        pw7 pw7VarW = bn1.w();
        pw7VarW.add(new u06(v06.q, j));
        pw7VarW.add(new u06(v06.w, j));
        if (z) {
            pw7VarW.add(new u06(v06.A, j));
        }
        if (z2) {
            pw7VarW.add(new u06(v06.F, j2));
        }
        if (a57Var != null) {
            pw7VarW.add(new u06(v06.G, a57Var.a));
        }
        return new w06(bn1.n(pw7VarW), false);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    public static final uad n0(h16 h16Var, long j, w04 w04Var, eh7 eh7Var) {
        float fH;
        float fH2;
        float fH3;
        float fH4;
        mb3 mb3VarT0;
        long jFloatToRawIntBits;
        boolean z;
        float fD;
        float fMax;
        float f2;
        float f3;
        w04Var.getClass();
        eh7Var.getClass();
        float fQ = Q(w04Var.y0(ky5.c));
        float f4 = fQ < 0.0f ? 0.0f : fQ;
        jhd jhdVar = h16Var.p.a;
        if (jhdVar == null) {
            jhd jhdVar2 = ky5.d;
            jhdVar2.getClass();
            fH = jhdVar2.a.h(j, w04Var);
            fH2 = jhdVar2.b.h(j, w04Var);
            fH3 = jhdVar2.c.h(j, w04Var);
            fH4 = jhdVar2.d.h(j, w04Var);
            if (fH >= 0.0f) {
            }
            StringBuilder sbT = cg5.t("Corner size in Px can't be negative(topStart = ", fH, ", topEnd = ", fH2, ", bottomEnd = ");
            sbT.append(fH3);
            sbT.append(", bottomStart = ");
            sbT.append(fH4);
            sbT.append(")!");
            throw new IllegalArgumentException(sbT.toString().toString());
        }
        float fH5 = jhdVar.a.h(j, w04Var);
        float fH6 = jhdVar.b.h(j, w04Var);
        float fH7 = jhdVar.c.h(j, w04Var);
        float fH8 = jhdVar.d.h(j, w04Var);
        if (Math.abs(fH5) > Float.MAX_VALUE || Math.abs(fH6) > Float.MAX_VALUE || Math.abs(fH7) > Float.MAX_VALUE || Math.abs(fH8) > Float.MAX_VALUE) {
            mb3VarT0 = null;
        } else {
            if (fH5 < 0.0f) {
                fH5 = 0.0f;
            }
            if (fH6 < 0.0f) {
                fH6 = 0.0f;
            }
            if (fH7 < 0.0f) {
                fH7 = 0.0f;
            }
            if (fH8 < 0.0f) {
                f3 = fH7;
                f2 = 0.0f;
            } else {
                float f5 = fH7;
                f2 = fH8;
                f3 = f5;
            }
            mb3VarT0 = t0(fH5, fH6, f3, f2, j, eh7Var);
        }
        if (mb3VarT0 == null) {
            jhd jhdVar3 = ky5.d;
            jhdVar3.getClass();
            fH = jhdVar3.a.h(j, w04Var);
            fH2 = jhdVar3.b.h(j, w04Var);
            fH3 = jhdVar3.c.h(j, w04Var);
            fH4 = jhdVar3.d.h(j, w04Var);
            if (fH >= 0.0f || fH2 < 0.0f || fH3 < 0.0f || fH4 < 0.0f) {
                StringBuilder sbT2 = cg5.t("Corner size in Px can't be negative(topStart = ", fH, ", topEnd = ", fH2, ", bottomEnd = ");
                sbT2.append(fH3);
                sbT2.append(", bottomStart = ");
                sbT2.append(fH4);
                sbT2.append(")!");
                throw new IllegalArgumentException(sbT2.toString().toString());
            }
            mb3VarT0 = t0(fH, fH2, fH3, fH4, j, eh7Var);
            if (!a0(mb3VarT0)) {
                mb3VarT0 = null;
            }
            if (mb3VarT0 == null) {
                mb3VarT0 = mb3.e;
            }
        } else {
            if (!a0(mb3VarT0)) {
                mb3VarT0 = null;
            }
            if (mb3VarT0 == null) {
                jhd jhdVar4 = ky5.d;
                jhdVar4.getClass();
                fH = jhdVar4.a.h(j, w04Var);
                fH2 = jhdVar4.b.h(j, w04Var);
                fH3 = jhdVar4.c.h(j, w04Var);
                fH4 = jhdVar4.d.h(j, w04Var);
                if (fH >= 0.0f) {
                }
                StringBuilder sbT3 = cg5.t("Corner size in Px can't be negative(topStart = ", fH, ", topEnd = ", fH2, ", bottomEnd = ");
                sbT3.append(fH3);
                sbT3.append(", bottomStart = ");
                sbT3.append(fH4);
                sbT3.append(")!");
                throw new IllegalArgumentException(sbT3.toString().toString());
            }
        }
        mb3 mb3Var = mb3VarT0;
        um umVar = h16Var.p.i;
        float fQ2 = -1.0f;
        if (umVar instanceof rg1) {
            jFloatToRawIntBits = l0(eh7Var == eh7.q ? ((rg1) umVar).a : -((rg1) umVar).a, ((rg1) umVar).b, qt.w(j));
        } else if (umVar instanceof og1) {
            jFloatToRawIntBits = l0(((og1) umVar).b(), -1.0f, qt.w(j));
        } else {
            long jA = umVar.a(0L, d26.L(j), eh7Var);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jA & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jA >> 32))) << 32);
        }
        long j2 = jFloatToRawIntBits;
        tz5 tz5Var = h16Var.p.b;
        tz5Var.getClass();
        float fB = w04Var.b();
        cf4 cf4Var = (Math.abs(fB) > Float.MAX_VALUE || fB <= 0.0f || !Z(j)) ? null : new cf4(ysf.b(j) / fB);
        float fT = zsk.t(Q(w04Var.y0(((cf4) o0(tz5Var.e, cf4Var, r06.z)).q)), 0.0f, 256.0f);
        float f6 = fT > 256.0f ? 256.0f : fT;
        float fY0 = w04Var.y0(tz5Var.c);
        float fB2 = ysf.b(j);
        Float fValueOf = Float.valueOf(fB2);
        if (Math.abs(fB2) > Float.MAX_VALUE || fB2 <= 0.0f) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        float f7 = tz5Var.a;
        float f8 = tz5Var.f;
        float fT2 = zsk.t(tz5Var.b * fFloatValue, 0.0f, fFloatValue);
        float fQ3 = Q(zsk.t(fY0, 0.0f, 16384.0f));
        float fFloatValue2 = ((Number) o0(tz5Var.d, cf4Var, q06.z)).floatValue();
        float f9 = tz5Var.g;
        u1d u1dVar = tz5Var.h;
        if (!e77.i(u1dVar, akd.M)) {
            if (!(u1dVar instanceof t1d)) {
                qp3.c();
                return null;
            }
            fQ2 = Q(zsk.t(w04Var.y0(((t1d) u1dVar).q), 0.0f, 16384.0f));
        }
        tad tadVar = new tad(f7, f8, fT2, fQ3, fFloatValue2, f6, f9, fQ2);
        r16 r16Var = h16Var.p;
        float fMax2 = r16Var.c;
        long j3 = r16Var.d;
        float f10 = r16Var.e;
        long j4 = r16Var.f;
        long j5 = r16Var.g;
        float fP = P(w04Var.y0(r16Var.h), f4);
        float f11 = fP < 0.0f ? 0.0f : fP;
        r16 r16Var2 = h16Var.p;
        float f12 = r16Var2.j;
        float fOrdinal = r16Var2.k.ordinal();
        float fOrdinal2 = h16Var.p.l.ordinal();
        r16 r16Var3 = h16Var.p;
        float f13 = r16Var3.m * h16Var.l;
        float f14 = r16Var3.n;
        float f15 = r16Var3.o;
        float f16 = r16Var3.p;
        float f17 = r16Var3.q;
        float f18 = r16Var3.r;
        float f19 = r16Var3.s;
        h16Var.o.getClass();
        uad uadVar = new uad(tadVar, fMax2, j3, f10, j4, j5, f11, j2, f12, fOrdinal, fOrdinal2, f13, f14, f15, f16, f17, f18, f19, mb3Var, null);
        float f20 = f11;
        float fMax3 = f14;
        ey5 ey5Var = h16Var.o;
        w04Var.y0(20.0f);
        ey5Var.getClass();
        boolean z2 = ey5Var.a;
        if (!z2) {
            return uadVar;
        }
        if (z2) {
            fMax3 = Math.max(fMax3, 0.16f);
            z = true;
        } else {
            z = false;
        }
        float f21 = fMax3;
        if (z) {
            fMax2 = Math.max(fMax2, 0.58f);
            fMax = Math.max(f20, f4);
            fD = Math.max(wl2.d(j3), 0.32f);
        } else {
            fD = wl2.d(j3);
            fMax = f20;
        }
        return new uad(tadVar, fMax2, wl2.c(fD, j3), f10, j4, j5, fMax, j2, f12, fOrdinal, fOrdinal2, f13, f21, f15, f16, f17, f18, f19, mb3Var, null);
    }

    public static final p06 o(uad uadVar, jy5 jy5Var) {
        float f2 = jy5Var.d;
        tad tadVar = uadVar.a;
        float fP = P(tadVar.f, 0.0f);
        if (fP < 0.0f) {
            fP = 0.0f;
        }
        float f3 = fP * f2;
        float fT = zsk.t(P(tadVar.a, 0.0f), 0.0f, 1.0f);
        float fT2 = zsk.t(P(tadVar.b, 0.0f), 0.0f, 1.0f);
        float f4 = uadVar.b;
        long j = uadVar.c;
        float fT3 = zsk.t(P(tadVar.e, 0.0f), 0.0f, 1.0f);
        float f5 = uadVar.d;
        long j2 = uadVar.e;
        long j3 = uadVar.f;
        float f6 = uadVar.g * f2;
        float fT4 = (zsk.t(f3, 0.0f, 1.0f) * 0.5f) + (0.57735f * f3);
        float fP2 = P(tadVar.c, 0.0f);
        if (fP2 < 0.0f) {
            fP2 = 0.0f;
        }
        float f7 = fP2 * f2;
        float f8 = uadVar.i;
        float f9 = uadVar.j;
        float f10 = uadVar.k;
        float f11 = uadVar.m;
        float f12 = uadVar.n;
        float f13 = uadVar.o;
        float fP3 = P(tadVar.d, 0.0f);
        if (fP3 < 0.0f) {
            fP3 = 0.0f;
        }
        float f14 = fP3 * f2;
        float f15 = uadVar.p;
        float f16 = uadVar.q;
        float f17 = uadVar.r;
        mb3 mb3Var = uadVar.s;
        mb3 mb3Var2 = new mb3(mb3Var.a * f2, mb3Var.b * f2, mb3Var.c * f2, mb3Var.d * f2);
        long j4 = rma.j(f2, uadVar.h);
        float f18 = 2.0f * f2;
        float f19 = tadVar.g;
        float f20 = tadVar.h;
        return new p06(jy5Var, fT, fT2, f4, j, fT3, f5, j2, j3, f6, f3, fT4, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, mb3Var2, j4, f18, f19, f20 >= 0.0f ? f20 * f2 : -1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object o0(qra qraVar, cf4 cf4Var, vt5 vt5Var) {
        if (qraVar instanceof ora) {
            return ((ora) qraVar).a;
        }
        Float f2 = null;
        if (!(qraVar instanceof pra)) {
            qp3.c();
            return null;
        }
        r2 r2Var = ((pra) qraVar).a;
        if (cf4Var != null) {
            float f3 = cf4Var.q;
            Float fValueOf = Float.valueOf(f3);
            if (Math.abs(f3) <= Float.MAX_VALUE && f3 > 0.0f) {
                f2 = fValueOf;
            }
        }
        if (f2 == null || f2.floatValue() <= ((nra) ql2.K0(r2Var)).a) {
            return ((nra) ql2.K0(r2Var)).b;
        }
        if (f2.floatValue() >= ((nra) ql2.S0(r2Var)).a) {
            return ((nra) ql2.S0(r2Var)).b;
        }
        Iterator<E> it = r2Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((nra) it.next()).a >= f2.floatValue()) {
                nra nraVar = (nra) r2Var.get(i - 1);
                nra nraVar2 = (nra) r2Var.get(i);
                float fFloatValue = f2.floatValue();
                float f4 = nraVar.a;
                float fT = zsk.t((fFloatValue - f4) / (nraVar2.a - f4), 0.0f, 1.0f);
                return vt5Var.g(nraVar.b, nraVar2.b, Float.valueOf(cg5.a(fT, 2.0f, 3.0f, fT * fT)));
            }
            i++;
        }
        i = -1;
        nra nraVar3 = (nra) r2Var.get(i - 1);
        nra nraVar4 = (nra) r2Var.get(i);
        float fFloatValue2 = f2.floatValue();
        float f5 = nraVar3.a;
        float fT2 = zsk.t((fFloatValue2 - f5) / (nraVar4.a - f5), 0.0f, 1.0f);
        return vt5Var.g(nraVar3.b, nraVar4.b, Float.valueOf(cg5.a(fT2, 2.0f, 3.0f, fT2 * fT2)));
    }

    public static qpb p(wv0 wv0Var) {
        return new qpb(bjb.p("cache_content_language_", wv0Var.name()));
    }

    public static final void p0(b5 b5Var, d8e d8eVar) {
        Object objG = d8eVar.k().q.g(i8e.g);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            w46.o();
            return;
        }
        d8e d8eVarL = d8eVar.l();
        if (d8eVarL != null) {
            Object objG2 = d8eVarL.k().q.g(i8e.e);
            if (objG2 == null) {
                objG2 = null;
            }
            if (objG2 != null) {
                Object objG3 = d8eVarL.k().q.g(i8e.f);
                zk2 zk2Var = (zk2) (objG3 != null ? objG3 : null);
                if (zk2Var == null || (zk2Var.a >= 0 && zk2Var.b >= 0)) {
                    if (d8eVar.k().q.c(i8e.L)) {
                        ArrayList arrayList = new ArrayList();
                        List listI = d8eVarL.i((4 & 1) != 0 ? !d8eVarL.b : false, (4 & 2) == 0);
                        int size = listI.size();
                        int i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            d8e d8eVar2 = (d8e) listI.get(i2);
                            if (d8eVar2.k().q.c(i8e.L)) {
                                arrayList.add(d8eVar2);
                                if (d8eVar2.c.w() < d8eVar.c.w()) {
                                    i++;
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        boolean zQ = q(arrayList);
                        int i3 = zQ ? 0 : i;
                        int i4 = zQ ? i : 0;
                        Object objG4 = d8eVar.k().q.g(i8e.L);
                        if (objG4 == null) {
                            objG4 = Boolean.FALSE;
                        }
                        b5Var.a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ztk.D(i3, i4, ((Boolean) objG4).booleanValue()).t);
                    }
                }
            }
        }
    }

    public static final boolean q(ArrayList arrayList) {
        List list;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = mp4.q;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i = 0;
                while (i < size) {
                    i++;
                    Object obj2 = arrayList.get(i);
                    d8e d8eVar = (d8e) obj2;
                    d8e d8eVar2 = (d8e) obj;
                    arrayList2.add(new rma((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (d8eVar2.g().d() >> 32)) - Float.intBitsToFloat((int) (d8eVar.g().d() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (d8eVar2.g().d() & 4294967295L)) - Float.intBitsToFloat((int) (d8eVar.g().d() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j = ((rma) ql2.K0(list)).a;
            } else {
                if (list.isEmpty()) {
                    a78.c("Empty collection can't be reduced.");
                }
                Object objK0 = ql2.K0(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i2 = 1;
                    while (true) {
                        objK0 = new rma(rma.i(((rma) objK0).a, ((rma) list.get(i2)).a));
                        if (i2 == size2) {
                            break;
                        }
                        i2++;
                    }
                }
                j = ((rma) objK0).a;
            }
            if (Float.intBitsToFloat((int) (j & 4294967295L)) >= Float.intBitsToFloat((int) (j >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static void q0(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + i0(parcel, i));
    }

    public static void r(Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final q27 r0(InputStream inputStream) {
        inputStream.getClass();
        return new q27(inputStream, new kbh());
    }

    public static final void s(int i) {
        if (i >= 1) {
            return;
        }
        ds.g(bjb.C(i, "Expected positive parallelism level, but got "));
    }

    public static int s0(int i) {
        int i2 = i - 1;
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = i6 | (i6 >>> 16);
        if (i7 < 4) {
            return 4;
        }
        return i7 + 1;
    }

    public static final long t(long j, long j2) {
        float fT = zsk.t(Float.intBitsToFloat((int) (j >> 32)), 0.0f, Float.intBitsToFloat((int) (j2 >> 32)));
        float fT2 = zsk.t(Float.intBitsToFloat((int) (j & 4294967295L)), 0.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)));
        return (((long) Float.floatToRawIntBits(fT)) << 32) | (((long) Float.floatToRawIntBits(fT2)) & 4294967295L);
    }

    public static final mb3 t0(float f2, float f3, float f4, float f5, long j, eh7 eh7Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        float f6 = f2 + f5;
        if (f6 > fMin) {
            float f7 = fMin / f6;
            f2 *= f7;
            f5 *= f7;
        }
        float f8 = f3 + f4;
        if (f8 > fMin) {
            float f9 = fMin / f8;
            f3 *= f9;
            f4 *= f9;
        }
        mb3 mb3Var = eh7Var == eh7.q ? new mb3(f2, f3, f4, f5) : new mb3(f3, f2, f5, f4);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float f10 = mb3Var.a;
        float f11 = mb3Var.b;
        double dK = K(fIntBitsToFloat, f10, f11);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        float f12 = mb3Var.c;
        double dMin = Math.min(dK, K(fIntBitsToFloat2, f11, f12));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
        float f13 = mb3Var.d;
        double dMin2 = Math.min(Math.min(dMin, K(fIntBitsToFloat3, f12, f13)), K(Float.intBitsToFloat(i2), f13, f10));
        return dMin2 == 1.0d ? mb3Var : new mb3((float) (((double) f10) * dMin2), (float) (((double) f11) * dMin2), (float) (((double) f12) * dMin2), (float) (((double) f13) * dMin2));
    }

    public static Bundle u(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iI0);
        return bundle;
    }

    public static final long u0(long j) {
        long j2 = 63 & j;
        int i = (int) j2;
        ned nedVar = in2.u;
        if (i != nedVar.c) {
            tna tnaVar = in2.x;
            if (i != tnaVar.c && i != in2.s.c && i != in2.t.c) {
                if (ili.a(j, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar))) {
                    return 0L;
                }
                if (i <= 15) {
                    return j;
                }
                return (i == nedVar.c || ((i == in2.v.c || i == in2.w.c) && Build.VERSION.SDK_INT < 34) || (i == tnaVar.c && Build.VERSION.SDK_INT < 36)) ? wl2.b(j, in2.e) : (j & (-64)) | (j2 - 1);
            }
        }
        return wl2.b(j, in2.e);
    }

    public static byte[] v(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iI0);
        return bArrCreateByteArray;
    }

    public static int v0(Parcel parcel) {
        int i = parcel.readInt();
        int iI0 = i0(parcel, i);
        char c2 = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new wjd("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iI0 + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new wjd(sb.toString(), parcel);
    }

    public static byte[][] w(Parcel parcel, int i) {
        int iI0 = i0(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        byte[][] bArr = new byte[i2][];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iI0);
        return bArr;
    }

    public static final jy5 w0(jy5 jy5Var) {
        long jL = d26.L(jy5Var.a);
        return jy5.a(jy5Var, (((long) Float.floatToRawIntBits((int) (jL >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jL & 4294967295L))) & 4294967295L), 0L, 14);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object x0(la3 la3Var) {
        Object obj;
        yb3 yb3VarS = la3Var.s();
        ick.O(yb3VarS);
        ja3 ja3VarJ = ayc.J(la3Var);
        nc4 nc4Var = ja3VarJ instanceof nc4 ? (nc4) ja3VarJ : null;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        if (nc4Var != null) {
            ac3 ac3Var = nc4Var.v;
            if (oc4.c(ac3Var, yb3VarS)) {
                nc4Var.x = woiVar;
                nc4Var.u = 1;
                ac3Var.N(yb3VarS, nc4Var);
            } else {
                pgk pgkVar = new pgk(pgk.u);
                yb3 yb3VarO = yb3VarS.O(pgkVar);
                nc4Var.x = woiVar;
                nc4Var.u = 1;
                ac3Var.N(yb3VarO, nc4Var);
                if (pgkVar.t) {
                    ez4 ez4VarA = a8h.a();
                    je0 je0Var = ez4VarA.w;
                    if (!(je0Var != null ? je0Var.isEmpty() : true)) {
                        if (ez4VarA.u >= 4294967296L) {
                            nc4Var.x = woiVar;
                            nc4Var.u = 1;
                            ez4VarA.k0(nc4Var);
                        } else {
                            ez4VarA.l0(true);
                            try {
                                nc4Var.run();
                                do {
                                } while (ez4VarA.n0());
                            } catch (Throwable th) {
                                try {
                                    nc4Var.k(th);
                                } catch (Throwable th2) {
                                    ez4VarA.j0(true);
                                    throw th2;
                                }
                            }
                            ez4VarA.j0(true);
                        }
                    }
                    obj = woiVar;
                }
            }
            obj = jc3Var;
        } else {
            obj = woiVar;
        }
        return obj == jc3Var ? obj : woiVar;
    }

    public static void y0(Parcel parcel, int i, int i2) {
        int iI0 = i0(parcel, i);
        if (iI0 == i2) {
            return;
        }
        String hexString = Integer.toHexString(iI0);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iI0).length() + 4 + 1);
        lra.C(sb, "Expected size ", i2, " got ", iI0);
        throw new wjd(bjb.t(sb, " (0x", hexString, ")"), parcel);
    }

    public static void z0(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i).length() + 4 + 1);
        lra.C(sb, "Expected size ", i2, " got ", i);
        throw new wjd(bjb.t(sb, " (0x", hexString, ")"), parcel);
    }

    public Typeface A(Context context, Resources resources, int i, String str, int i2) {
        File fileJ = bn1.J(context);
        Typeface typefaceCreateFromFile = null;
        if (fileJ == null) {
            return null;
        }
        try {
            if (bn1.s(fileJ, resources, i)) {
                typefaceCreateFromFile = Typeface.createFromFile(fileJ.getPath());
            }
        } catch (RuntimeException unused) {
        } finally {
            fileJ.delete();
        }
        return typefaceCreateFromFile;
    }

    public abstract String D();

    public final woi U(bjd bjdVar, Iterable iterable) {
        woi woiVar = woi.a;
        if (iterable == null) {
            return woiVar;
        }
        jjd jjdVarF0 = bjdVar.f0(D());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    h(jjdVarF0, obj);
                    jjdVarF0.Z();
                    jjdVarF0.reset();
                }
            }
            bv3.l(jjdVarF0, null);
            return woiVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public final woi V(bjd bjdVar, Object obj) {
        woi woiVar = woi.a;
        if (obj == null) {
            return woiVar;
        }
        jjd jjdVarF0 = bjdVar.f0(D());
        try {
            h(jjdVarF0, obj);
            jjdVarF0.Z();
            bv3.l(jjdVarF0, null);
            return woiVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public final Object W(bjd bjdVar, Object obj, ja3 ja3Var) {
        if (obj == null) {
            return new Long(-1L);
        }
        jjd jjdVarF0 = bjdVar.f0(D());
        try {
            h(jjdVarF0, obj);
            jjdVarF0.Z();
            bv3.l(jjdVarF0, null);
            return e9e.o(bjdVar, ja3Var);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x00a8, TryCatch #0 {all -> 0x00a8, blocks: (B:12:0x0030, B:31:0x008e, B:22:0x0059, B:24:0x005f, B:26:0x0065, B:32:0x0095, B:21:0x004e), top: B:41:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a A[EDGE_INSN: B:30:0x008a->B:31:0x008e BREAK  A[LOOP:0: B:22:0x0059->B:32:0x0095]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[Catch: all -> 0x00a8, LOOP:0: B:22:0x0059->B:32:0x0095, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x00a8, blocks: (B:12:0x0030, B:31:0x008e, B:22:0x0059, B:24:0x005f, B:26:0x0065, B:32:0x0095, B:21:0x004e), top: B:41:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008a -> B:31:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable X(defpackage.bjd r10, java.util.Collection r11, defpackage.la3 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.ks4
            if (r0 == 0) goto L13
            r0 = r12
            ks4 r0 = (defpackage.ks4) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            ks4 r0 = new ks4
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.C
            int r1 = r0.E
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L34
            java.util.List r10 = r0.B
            java.util.Iterator r11 = r0.A
            jjd r1 = r0.z
            jjd r4 = r0.y
            java.util.List r5 = r0.x
            pw7 r6 = r0.w
            bjd r7 = r0.v
            defpackage.d26.N(r12)     // Catch: java.lang.Throwable -> La8
            goto L8e
        L34:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r3
        L3a:
            defpackage.d26.N(r12)
            if (r11 != 0) goto L42
            mp4 r9 = defpackage.mp4.q
            return r9
        L42:
            pw7 r12 = defpackage.bn1.w()
            java.lang.String r1 = r9.D()
            jjd r4 = r10.f0(r1)
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Throwable -> La8
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> La8
            r6 = r12
            r1 = r4
            r12 = r11
            r11 = r10
            r10 = r6
        L59:
            boolean r5 = r12.hasNext()     // Catch: java.lang.Throwable -> La8
            if (r5 == 0) goto La0
            java.lang.Object r5 = r12.next()     // Catch: java.lang.Throwable -> La8
            if (r5 == 0) goto L95
            r9.h(r1, r5)     // Catch: java.lang.Throwable -> La8
            r1.Z()     // Catch: java.lang.Throwable -> La8
            r1.reset()     // Catch: java.lang.Throwable -> La8
            r0.v = r11     // Catch: java.lang.Throwable -> La8
            r0.w = r6     // Catch: java.lang.Throwable -> La8
            r0.x = r10     // Catch: java.lang.Throwable -> La8
            r5 = r4
            jjd r5 = (defpackage.jjd) r5     // Catch: java.lang.Throwable -> La8
            r0.y = r5     // Catch: java.lang.Throwable -> La8
            r0.z = r1     // Catch: java.lang.Throwable -> La8
            r0.A = r12     // Catch: java.lang.Throwable -> La8
            r0.B = r10     // Catch: java.lang.Throwable -> La8
            r0.E = r2     // Catch: java.lang.Throwable -> La8
            java.lang.Object r5 = defpackage.e9e.o(r11, r0)     // Catch: java.lang.Throwable -> La8
            jc3 r7 = defpackage.jc3.q
            if (r5 != r7) goto L8a
            return r7
        L8a:
            r7 = r11
            r11 = r12
            r12 = r5
            r5 = r10
        L8e:
            r10.add(r12)     // Catch: java.lang.Throwable -> La8
            r12 = r11
            r10 = r5
            r11 = r7
            goto L59
        L95:
            java.lang.Long r5 = new java.lang.Long     // Catch: java.lang.Throwable -> La8
            r7 = -1
            r5.<init>(r7)     // Catch: java.lang.Throwable -> La8
            r10.add(r5)     // Catch: java.lang.Throwable -> La8
            goto L59
        La0:
            defpackage.bv3.l(r4, r3)
            pw7 r9 = defpackage.bn1.n(r6)
            return r9
        La8:
            r9 = move-exception
            throw r9     // Catch: java.lang.Throwable -> Laa
        Laa:
            r10 = move-exception
            defpackage.bv3.l(r4, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s06.X(bjd, java.util.Collection, la3):java.io.Serializable");
    }

    public abstract void h(jjd jjdVar, Object obj);

    public abstract Typeface x(Context context, wn5 wn5Var, Resources resources, int i);

    public abstract Typeface y(Context context, to5[] to5VarArr, int i);

    public Typeface z(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }
}
