package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import com.cinopsys.movieshows.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ick {
    public static xcd g;
    public static final x5a h;
    public static final zji m;
    public static final float[] a = {0.43602175f, 0.22247513f, 0.013928129f, 0.38510883f, 0.71690667f, 0.09710153f, 0.14308129f, 0.060618237f, 0.7141588f};
    public static final float[] b = {3.1343124f, -0.97874373f, 0.07194816f, -1.6172329f, 1.916114f, -0.2289863f, -0.490686f, 0.033449814f, 1.4052706f};
    public static final float[] c = {0.7706913f, 0.0056468793f, 0.04636898f, 0.34922713f, 0.93706733f, 0.252901f, -0.11203287f, 0.069691114f, 0.8516457f};
    public static final float[] d = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
    public static final float[] e = {1.2886301f, -0.002604977f, -0.06938761f, -0.53787726f, 1.0923469f, -0.29509315f, 0.21353269f, -0.08973064f, 1.1892171f};
    public static final float[] f = {1.0000001f, 1.0f, 1.0000001f, 0.3963378f, -0.105561346f, -0.08948418f, 0.21580376f, -0.06385418f, -1.2914855f};
    public static final zji i = new zji(new n4i(14), new wwi(1));
    public static final zji j = new zji(new n4i(15), new n4i(16));
    public static final zji k = new zji(new n4i(17), new n4i(18));
    public static final zji l = new zji(new n4i(19), new n4i(20));
    public static final zji n = new zji(new n4i(23), new n4i(24));
    public static final zji o = new zji(new n4i(25), new n4i(26));
    public static final zji p = new zji(new n4i(27), new n4i(28));
    public static final zji q = new zji(new n4i(29), new wwi(0));

    static {
        byte b2 = 22;
        h = new x5a(b2);
        m = new zji(new n4i((byte) 21), new n4i(b2));
    }

    public static final int A(float f2) {
        return Math.round((float) Math.ceil(f2));
    }

    public static boolean A0(String str) {
        return str == null || str.isEmpty();
    }

    public static final int B(float f2) {
        return (int) ((zsk.t(f2, 0.0f, 1.0f) * 255.0f) + 0.5f);
    }

    public static final float B0(float f2, float f3, float f4, int i2, float[] fArr) {
        return (fArr[i2 + 6] * f4) + (fArr[i2 + 3] * f3) + (fArr[i2] * f2);
    }

    public static final byte C(char c2) {
        if (c2 < '~') {
            return y42.b[c2];
        }
        return (byte) 0;
    }

    public static byte[] C0(ln3 ln3Var) {
        ln3Var.getClass();
        HashMap map = ln3Var.a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    D0(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(dataOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e2) {
            df8.e().d(sp3.a, "Error in Data#toByteArray: ", e2);
            return new byte[0];
        }
    }

    public static final double D(long j2, long j3) {
        return E(new a4g(((j2 >> 16) & 255) / 255.0f, ((j2 >> 8) & 255) / 255.0f, (j2 & 255) / 255.0f), new a4g(((j3 >> 16) & 255) / 255.0f, ((j3 >> 8) & 255) / 255.0f, (j3 & 255) / 255.0f));
    }

    public static final void D0(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        int i2;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                ds.i(bjb.p("Unsupported value type ", r1d.a(obj.getClass()).d()));
                return;
            }
            Object[] objArr = (Object[]) obj;
            kg2 kg2VarA = r1d.a(objArr.getClass());
            if (kg2VarA.equals(r1d.a(Boolean[].class))) {
                i2 = 8;
            } else if (kg2VarA.equals(r1d.a(Byte[].class))) {
                i2 = 9;
            } else if (kg2VarA.equals(r1d.a(Integer[].class))) {
                i2 = 10;
            } else if (kg2VarA.equals(r1d.a(Long[].class))) {
                i2 = 11;
            } else if (kg2VarA.equals(r1d.a(Float[].class))) {
                i2 = 12;
            } else if (kg2VarA.equals(r1d.a(Double[].class))) {
                i2 = 13;
            } else {
                if (!kg2VarA.equals(r1d.a(String[].class))) {
                    ds.i(bjb.p("Unsupported value type ", r1d.a(objArr.getClass()).c()));
                    return;
                }
                i2 = 14;
            }
            dataOutputStream.writeByte(i2);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i2 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i2 == 9) {
                    Byte b2 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b2 != null ? b2.byteValue() : (byte) 0);
                } else if (i2 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i2 == 11) {
                    Long l2 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l2 != null ? l2.longValue() : 0L);
                } else if (i2 == 12) {
                    Float f2 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f2 != null ? f2.floatValue() : 0.0f);
                } else if (i2 == 13) {
                    Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d2 != null ? d2.doubleValue() : 0.0d);
                } else if (i2 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public static final float E(a4g a4gVar, a4g a4gVar2) {
        float fO0 = o0(a4gVar);
        float fO1 = o0(a4gVar2);
        return (Math.max(fO0, fO1) + 0.05f) / (Math.min(fO0, fO1) + 0.05f);
    }

    public static final String E0(ih1 ih1Var) {
        String str;
        String str2;
        ih1Var.getClass();
        StringBuilder sb = new StringBuilder("DebugMessage: ");
        sb.append(ih1Var.c);
        sb.append(". ErrorCode: ");
        int i2 = ih1Var.a;
        if (i2 != 12) {
            switch (i2) {
                case -3:
                    str = "SERVICE_TIMEOUT";
                    break;
                case -2:
                    str = "FEATURE_NOT_SUPPORTED";
                    break;
                case -1:
                    str = "SERVICE_DISCONNECTED";
                    break;
                case 0:
                    str = "OK";
                    break;
                case 1:
                    str = "USER_CANCELED";
                    break;
                case 2:
                    str = "SERVICE_UNAVAILABLE";
                    break;
                case 3:
                    str = "BILLING_UNAVAILABLE";
                    break;
                case 4:
                    str = "ITEM_UNAVAILABLE";
                    break;
                case 5:
                    str = "DEVELOPER_ERROR";
                    break;
                case 6:
                    str = "ERROR";
                    break;
                case 7:
                    str = "ITEM_ALREADY_OWNED";
                    break;
                case 8:
                    str = "ITEM_NOT_OWNED";
                    break;
                default:
                    str = "UNKNOWN_BILLING_RESPONSE_CODE (" + i2 + ')';
                    break;
            }
        } else {
            str = "NETWORK_ERROR";
        }
        sb.append(str);
        sb.append(". SubResponseCode: ");
        int i3 = ih1Var.b;
        if (i3 == 0) {
            str2 = "NO_APPLICABLE_SUB_RESPONSE_CODE";
        } else if (i3 == 1) {
            str2 = "PAYMENT_DECLINED_DUE_TO_INSUFFICIENT_FUNDS";
        } else if (i3 != 2) {
            str2 = "UNKNOWN_SUB_RESPONSE_CODE (" + i3 + ')';
        } else {
            str2 = "USER_INELIGIBLE";
        }
        return tb2.p(sb, str2, '.');
    }

    public static final long F(long j2, yk4 yk4Var) {
        long j3;
        int iOrdinal = yk4Var.ordinal();
        if (iOrdinal == 2) {
            j3 = 1;
        } else if (iOrdinal == 3) {
            j3 = 1000;
        } else if (iOrdinal == 4) {
            j3 = 60000;
        } else if (iOrdinal == 5) {
            j3 = 3600000;
        } else {
            if (iOrdinal != 6) {
                qp3.i("Wrong unit for millisMultiplier: ", yk4Var);
                return 0L;
            }
            j3 = 86400000;
        }
        if (j2 == 0) {
            return 0L;
        }
        if (j2 == 1) {
            if (j3 <= 4611686018427387903L) {
                return j3;
            }
        } else if (j3 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j2)) - Long.numberOfLeadingZeros(j3);
            if (iNumberOfLeadingZeros < 63) {
                return j2 * j3;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j4 = j2 * j3;
                if (j4 <= 4611686018427387903L) {
                    return j4;
                }
            }
        } else if (j2 <= 4611686018427387903L) {
            return j2;
        }
        return 4611686018427387903L;
    }

    public static final String F0(int i2) {
        if (i2 == 0) {
            return "android.widget.Button";
        }
        if (i2 == 1) {
            return "android.widget.CheckBox";
        }
        if (i2 == 3) {
            return "android.widget.RadioButton";
        }
        if (i2 == 5) {
            return "android.widget.ImageView";
        }
        if (i2 == 6) {
            return "android.widget.Spinner";
        }
        if (i2 == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    public static StaticLayout G(CharSequence charSequence, TextPaint textPaint, int i2, int i3, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i4, TextUtils.TruncateAt truncateAt, int i5, int i6, boolean z, int i7, int i8, int i9, int i10) {
        if (i3 < 0) {
            k17.a("invalid start value");
        }
        int length = charSequence.length();
        if (i3 < 0 || i3 > length) {
            k17.a("invalid end value");
        }
        if (i4 < 0) {
            k17.a("invalid maxLines value");
        }
        if (i2 < 0) {
            k17.a("invalid width value");
        }
        if (i5 < 0) {
            k17.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i3, textPaint, i2);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i4);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i5);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i7);
        builderObtain.setHyphenationFrequency(i10);
        builderObtain.setIndents(null, null);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            p37.p(builderObtain, i6);
        }
        if (i11 >= 28) {
            n50.m(builderObtain);
        }
        if (i11 >= 33) {
            i70.n(builderObtain, i8, i9);
        }
        if (i11 >= 35) {
            r6g.a(builderObtain);
        }
        return builderObtain.build();
    }

    public static final String G0(byte b2) {
        if (b2 == 1) {
            return "quotation mark '\"'";
        }
        if (b2 == 2) {
            return "string escape sequence '\\'";
        }
        if (b2 == 4) {
            return "comma ','";
        }
        if (b2 == 5) {
            return "colon ':'";
        }
        if (b2 == 6) {
            return "start of the object '{'";
        }
        if (b2 == 7) {
            return "end of the object '}'";
        }
        if (b2 == 8) {
            return "start of the array '['";
        }
        if (b2 == 9) {
            return "end of the array ']'";
        }
        if (b2 == 10) {
            return "end of the input";
        }
        return b2 == 127 ? "invalid token" : "valid token";
    }

    public static final gck H(Context context, n33 n33Var) {
        pgd pgdVar;
        String name;
        zgd zgdVarE;
        rgg rggVar;
        boolean zContainsKey;
        context.getClass();
        pck pckVar = new pck(n33Var.c);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        l9e l9eVar = pckVar.a;
        l9eVar.getClass();
        dvg dvgVar = n33Var.d;
        byte b2 = 12;
        if (context.getResources().getBoolean(R.bool.workmanager_test_configuration)) {
            pgdVar = new pgd(applicationContext, null);
            pgdVar.i = true;
        } else {
            if (xcg.X0("androidx.work.workdb")) {
                ds.i("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                return null;
            }
            pgd pgdVar2 = new pgd(applicationContext, "androidx.work.workdb");
            pgdVar2.h = new bh(applicationContext, b2);
            pgdVar = pgdVar2;
        }
        pgdVar.f = l9eVar;
        dh2 dh2Var = new dh2();
        ArrayList arrayList = pgdVar.d;
        arrayList.add(dh2Var);
        pgdVar.a(cm9.h);
        pgdVar.a(new lad(applicationContext, 2, 3));
        pgdVar.a(cm9.i);
        pgdVar.a(cm9.j);
        pgdVar.a(new lad(applicationContext, 5, 6));
        pgdVar.a(cm9.k);
        pgdVar.a(cm9.l);
        pgdVar.a(cm9.m);
        pgdVar.a(new lad(applicationContext));
        pgdVar.a(new lad(applicationContext, 10, 11));
        pgdVar.a(cm9.d);
        pgdVar.a(cm9.e);
        pgdVar.a(cm9.f);
        pgdVar.a(cm9.g);
        pgdVar.a(new lad(applicationContext, 21, 22));
        pgdVar.n = false;
        pgdVar.o = true;
        pgdVar.p = true;
        Executor executor = pgdVar.f;
        Executor executor2 = pgdVar.g;
        if (executor == null) {
            if (executor2 == null) {
                yd0 yd0Var = zd0.h;
                pgdVar.g = yd0Var;
                pgdVar.f = yd0Var;
            } else {
                pgdVar.f = executor2;
            }
        } else if (executor2 == null) {
            pgdVar.g = executor;
        }
        LinkedHashSet linkedHashSet = pgdVar.l;
        boolean zIsEmpty = linkedHashSet.isEmpty();
        LinkedHashSet linkedHashSet2 = pgdVar.k;
        if (!zIsEmpty) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                    ds.g(bjb.C(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        qgg xw2Var = pgdVar.h;
        if (xw2Var == null) {
            xw2Var = new xw2(b2);
        }
        qgg qggVar = xw2Var;
        boolean z = pgdVar.i;
        Context context2 = pgdVar.b;
        Object systemService = context2.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        sgd sgdVar = (activityManager == null || activityManager.isLowRamDevice()) ? sgd.q : sgd.t;
        Executor executor3 = pgdVar.f;
        if (executor3 == null) {
            ds.i("Required value was null.");
            return null;
        }
        Executor executor4 = pgdVar.g;
        if (executor4 == null) {
            ds.i("Required value was null.");
            return null;
        }
        up3 up3Var = new up3(context2, pgdVar.c, qggVar, pgdVar.j, arrayList, z, sgdVar, executor3, executor4, pgdVar.n, pgdVar.o, linkedHashSet2, pgdVar.e, pgdVar.m, pgdVar.p);
        Class clsB = pgdVar.a.b();
        clsB.getClass();
        Package r0 = clsB.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsB.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, clsB.getClassLoader());
            cls.getClass();
            ugd ugdVar = (ugd) cls.getDeclaredConstructor(null).newInstance(null);
            ugdVar.getClass();
            ugdVar.k = true;
            try {
                zgdVarE = ugdVar.e();
                zgdVarE.getClass();
            } catch (zca unused) {
                zgdVarE = null;
            }
            if (zgdVarE == null) {
                new bm2(up3Var, new u3d(ugdVar));
                throw null;
            }
            ugdVar.e = new bm2(up3Var, zgdVarE);
            ugdVar.f = ugdVar.d();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set setH = ugdVar.h();
            int size = setH.size();
            boolean[] zArr = new boolean[size];
            Iterator it2 = setH.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                int i2 = -1;
                List list = up3Var.n;
                if (zHasNext) {
                    kg2 kg2Var = (kg2) it2.next();
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i3 = size2 - 1;
                            if (kg2Var.e(list.get(size2))) {
                                zArr[size2] = true;
                                i2 = size2;
                                break;
                            }
                            if (i3 < 0) {
                                break;
                            }
                            size2 = i3;
                        }
                    }
                    if (i2 < 0) {
                        vbd.r(kg2Var.c(), ") is missing in the database configuration.", "A required auto migration spec (");
                        return null;
                    }
                    linkedHashMap.put(kg2Var, list.get(i2));
                } else {
                    int size3 = list.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i4 = size3 - 1;
                            if (size3 >= size || !zArr[size3]) {
                                ds.i("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                return null;
                            }
                            if (i4 < 0) {
                                break;
                            }
                            size3 = i4;
                        }
                    }
                    for (bm9 bm9Var : ugdVar.c(linkedHashMap)) {
                        byte b3 = bm9Var.a;
                        byte b4 = bm9Var.b;
                        u9a u9aVar = up3Var.d;
                        LinkedHashMap linkedHashMap2 = u9aVar.a;
                        if (linkedHashMap2.containsKey(Integer.valueOf(b3))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(b3));
                            if (map == null) {
                                map = np4.q;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(b4));
                        } else {
                            zContainsKey = false;
                        }
                        if (!zContainsKey) {
                            u9aVar.a(bm9Var);
                        }
                    }
                    LinkedHashMap linkedHashMapI = ugdVar.i();
                    boolean[] zArr2 = new boolean[linkedHashMapI.size()];
                    Iterator it3 = linkedHashMapI.entrySet().iterator();
                    while (true) {
                        boolean zHasNext2 = it3.hasNext();
                        List list2 = up3Var.m;
                        if (!zHasNext2) {
                            int size4 = list2.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i5 = size4 - 1;
                                    if (!zArr2[size4]) {
                                        ds.i(bjb.m(list2.get(size4), "Unexpected type converter ", ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."));
                                        return null;
                                    }
                                    if (i5 < 0) {
                                        break;
                                    }
                                    size4 = i5;
                                }
                            }
                            ugdVar.c = up3Var.h;
                            ugdVar.d = new j70(up3Var.i);
                            Executor executor5 = ugdVar.c;
                            if (executor5 == null) {
                                e77.X("internalQueryExecutor");
                                throw null;
                            }
                            da3 da3VarA = bv3.a(i53.G(e77.w(executor5), jn4.q()));
                            ugdVar.a = da3VarA;
                            yb3 yb3Var = da3VarA.q;
                            j70 j70Var = ugdVar.d;
                            if (j70Var == null) {
                                e77.X("internalTransactionExecutor");
                                throw null;
                            }
                            ugdVar.b = yb3Var.O(e77.w(j70Var));
                            ugdVar.h = up3Var.f;
                            bm2 bm2Var = ugdVar.e;
                            if (bm2Var == null) {
                                e77.X("connectionManager");
                                throw null;
                            }
                            rgg rggVarJ = bm2Var.j();
                            if (rggVarJ == null) {
                                rggVarJ = null;
                                break;
                            }
                            while (!(rggVarJ instanceof zob)) {
                                if (!(rggVarJ instanceof uz3)) {
                                    rggVarJ = null;
                                    break;
                                }
                                rggVarJ = ((uz3) rggVarJ).c();
                            }
                            bm2 bm2Var2 = ugdVar.e;
                            if (bm2Var2 == null) {
                                e77.X("connectionManager");
                                throw null;
                            }
                            rgg rggVarJ2 = bm2Var2.j();
                            if (rggVarJ2 != null) {
                                while (true) {
                                    if (!(rggVarJ2 instanceof pm0)) {
                                        if (!(rggVarJ2 instanceof uz3)) {
                                            break;
                                        }
                                        rggVarJ2 = ((uz3) rggVarJ2).c();
                                    } else {
                                        rggVar = rggVarJ2;
                                    }
                                }
                                rggVar = null;
                            } else {
                                rggVar = null;
                            }
                            WorkDatabase workDatabase = (WorkDatabase) ugdVar;
                            Context applicationContext2 = context.getApplicationContext();
                            applicationContext2.getClass();
                            frh frhVar = new frh(applicationContext2, pckVar);
                            ssb ssbVar = new ssb(context.getApplicationContext(), n33Var, pckVar, workDatabase);
                            return new gck(context.getApplicationContext(), n33Var, pckVar, workDatabase, (List) hck.z.o(context, n33Var, pckVar, workDatabase, frhVar, ssbVar), ssbVar, frhVar);
                        }
                        Map.Entry entry = (Map.Entry) it3.next();
                        kg2 kg2Var2 = (kg2) entry.getKey();
                        for (kg2 kg2Var3 : (List) entry.getValue()) {
                            int size5 = list2.size() - 1;
                            if (size5 < 0) {
                                size5 = -1;
                                break;
                            }
                            while (true) {
                                int i6 = size5 - 1;
                                if (kg2Var3.e(list2.get(size5))) {
                                    zArr2[size5] = true;
                                    break;
                                }
                                if (i6 < 0) {
                                    size5 = -1;
                                    break;
                                }
                                size5 = i6;
                            }
                            if (size5 < 0) {
                                vbd.o("A required type converter (", kg2Var3.c(), ") for ", kg2Var2.c(), " is missing in the database configuration.");
                                return null;
                            }
                            Object obj = list2.get(size5);
                            kg2Var3.getClass();
                            obj.getClass();
                            ugdVar.j.put(kg2Var3, obj);
                        }
                    }
                }
            }
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("Cannot find implementation for " + clsB.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot access the constructor " + clsB.getCanonicalName(), e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Failed to create an instance of " + clsB.getCanonicalName(), e4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [gt5] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void H0(pz3 pz3Var, Object obj, gt5 gt5Var) {
        aca acaVar;
        if (!((rr9) pz3Var).q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var = ((rr9) pz3Var).q.w;
        ci7 ci7VarS = rn3.S(pz3Var);
        while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 262144) != 0) {
                while (rr9Var != null) {
                    if ((rr9Var.u & 262144) != 0) {
                        ?? K = rr9Var;
                        ?? h4aVar = 0;
                        while (K != 0) {
                            if (K instanceof uhi) {
                                uhi uhiVar = (uhi) K;
                                if (!(obj.equals(uhiVar.v()) ? ((Boolean) gt5Var.j(uhiVar)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((K.u & 262144) != 0 && (K instanceof sz3)) {
                                rr9 rr9Var2 = ((sz3) K).H;
                                int i2 = 0;
                                K = K;
                                h4aVar = h4aVar;
                                while (rr9Var2 != null) {
                                    if ((rr9Var2.u & 262144) != 0) {
                                        i2++;
                                        h4aVar = h4aVar;
                                        if (i2 == 1) {
                                            K = rr9Var2;
                                        } else {
                                            if (h4aVar == 0) {
                                                h4aVar = new h4a(0, new rr9[16]);
                                            }
                                            if (K != 0) {
                                                h4aVar.b(K);
                                                K = 0;
                                            }
                                            h4aVar.b(rr9Var2);
                                        }
                                    }
                                    rr9Var2 = rr9Var2.x;
                                    K = K;
                                    h4aVar = h4aVar;
                                }
                                if (i2 != 1) {
                                }
                            }
                            K = rn3.K(h4aVar);
                        }
                    }
                    rr9Var = rr9Var.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, pz3, uhi] */
    /* JADX WARN: Type inference failed for: r12v0, types: [gt5] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final void I0(uhi uhiVar, gt5 gt5Var) {
        aca acaVar;
        rr9 rr9Var = (rr9) uhiVar;
        if (!rr9Var.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var2 = rr9Var.q.w;
        ci7 ci7VarS = rn3.S(uhiVar);
        while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 262144) != 0) {
                while (rr9Var2 != null) {
                    if ((rr9Var2.u & 262144) != 0) {
                        ?? K = rr9Var2;
                        ?? h4aVar = 0;
                        while (K != 0) {
                            boolean zBooleanValue = true;
                            if (K instanceof uhi) {
                                uhi uhiVar2 = (uhi) K;
                                if (e77.i(uhiVar.v(), uhiVar2.v()) && uhiVar.getClass() == uhiVar2.getClass()) {
                                    zBooleanValue = ((Boolean) gt5Var.j(uhiVar2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((K.u & 262144) != 0 && (K instanceof sz3)) {
                                rr9 rr9Var3 = ((sz3) K).H;
                                int i2 = 0;
                                K = K;
                                h4aVar = h4aVar;
                                while (rr9Var3 != null) {
                                    if ((rr9Var3.u & 262144) != 0) {
                                        i2++;
                                        h4aVar = h4aVar;
                                        if (i2 == 1) {
                                            K = rr9Var3;
                                        } else {
                                            if (h4aVar == 0) {
                                                h4aVar = new h4a(0, new rr9[16]);
                                            }
                                            if (K != 0) {
                                                h4aVar.b(K);
                                                K = 0;
                                            }
                                            h4aVar.b(rr9Var3);
                                        }
                                    }
                                    rr9Var3 = rr9Var3.x;
                                    K = K;
                                    h4aVar = h4aVar;
                                }
                                if (i2 != 1) {
                                }
                            }
                            K = rn3.K(h4aVar);
                        }
                    }
                    rr9Var2 = rr9Var2.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var2 = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
    }

    public static final a4g J(a4g a4gVar, a4g a4gVar2, float f2, boolean z) {
        if (E(a4gVar, a4gVar2) >= f2) {
            return a4gVar;
        }
        float f3 = 0.0f;
        float f4 = 1.0f;
        a4g a4gVar3 = z ? new a4g(1.0f, 1.0f, 1.0f) : new a4g(0.0f, 0.0f, 0.0f);
        for (int i2 = 0; i2 < 12; i2++) {
            float f5 = (f3 + f4) / 2.0f;
            if (E(h0(a4gVar, a4gVar3, f5), a4gVar2) >= f2) {
                f4 = f5;
            } else {
                f3 = f5;
            }
        }
        return h0(a4gVar, a4gVar3, f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [gt5] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final void J0(rr9 rr9Var, String str, gt5 gt5Var) {
        if (!rr9Var.q.F) {
            j17.c("visitSubtreeIf called on an unattached node");
        }
        h4a h4aVar = new h4a(0, new rr9[16]);
        rr9 rr9Var2 = rr9Var.q;
        rr9 rr9Var3 = rr9Var2.x;
        if (rr9Var3 == null) {
            rn3.p(h4aVar, rr9Var2);
        } else {
            h4aVar.b(rr9Var3);
        }
        while (true) {
            int i2 = h4aVar.u;
            if (i2 == 0) {
                return;
            }
            rr9 rr9Var4 = (rr9) h4aVar.m(i2 - 1);
            if ((rr9Var4.v & 262144) != 0) {
                rr9 rr9Var5 = rr9Var4;
                while (true) {
                    if (rr9Var5 != null && rr9Var5.F) {
                        if ((rr9Var5.u & 262144) != 0) {
                            ?? K = rr9Var5;
                            ?? h4aVar2 = 0;
                            while (K != 0) {
                                if (K instanceof uhi) {
                                    uhi uhiVar = (uhi) K;
                                    thi thiVar = str.equals(uhiVar.v()) ? (thi) gt5Var.j(uhiVar) : thi.q;
                                    if (thiVar == thi.u) {
                                        return;
                                    }
                                    if (thiVar == thi.t) {
                                        break;
                                    }
                                } else if ((K.u & 262144) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var6 = ((sz3) K).H;
                                    int i3 = 0;
                                    K = K;
                                    h4aVar2 = h4aVar2;
                                    while (rr9Var6 != null) {
                                        if ((rr9Var6.u & 262144) != 0) {
                                            i3++;
                                            h4aVar2 = h4aVar2;
                                            if (i3 == 1) {
                                                K = rr9Var6;
                                            } else {
                                                if (h4aVar2 == 0) {
                                                    h4aVar2 = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar2.b(K);
                                                    K = 0;
                                                }
                                                h4aVar2.b(rr9Var6);
                                            }
                                        }
                                        rr9Var6 = rr9Var6.x;
                                        K = K;
                                        h4aVar2 = h4aVar2;
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar2);
                            }
                        }
                        rr9Var5 = rr9Var5.x;
                    }
                }
            }
            rn3.p(h4aVar, rr9Var4);
        }
    }

    public static final long K(long j2, long j3, double d2, boolean z) {
        return J(new a4g(((j2 >> 16) & 255) / 255.0f, ((j2 >> 8) & 255) / 255.0f, (j2 & 255) / 255.0f), new a4g(((j3 >> 16) & 255) / 255.0f, ((j3 >> 8) & 255) / 255.0f, (j3 & 255) / 255.0f), (float) d2, z).a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, uhi] */
    /* JADX WARN: Type inference failed for: r14v0, types: [gt5] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void K0(uhi uhiVar, gt5 gt5Var) {
        rr9 rr9Var = (rr9) uhiVar;
        if (!rr9Var.q.F) {
            j17.c("visitSubtreeIf called on an unattached node");
        }
        h4a h4aVar = new h4a(0, new rr9[16]);
        rr9 rr9Var2 = rr9Var.q;
        rr9 rr9Var3 = rr9Var2.x;
        if (rr9Var3 == null) {
            rn3.p(h4aVar, rr9Var2);
        } else {
            h4aVar.b(rr9Var3);
        }
        while (true) {
            int i2 = h4aVar.u;
            if (i2 == 0) {
                return;
            }
            rr9 rr9Var4 = (rr9) h4aVar.m(i2 - 1);
            if ((rr9Var4.v & 262144) != 0) {
                rr9 rr9Var5 = rr9Var4;
                while (true) {
                    if (rr9Var5 != null && rr9Var5.F) {
                        if ((rr9Var5.u & 262144) != 0) {
                            ?? K = rr9Var5;
                            ?? h4aVar2 = 0;
                            while (K != 0) {
                                if (K instanceof uhi) {
                                    uhi uhiVar2 = (uhi) K;
                                    thi thiVar = (e77.i(uhiVar.v(), uhiVar2.v()) && uhiVar.getClass() == uhiVar2.getClass()) ? (thi) gt5Var.j(uhiVar2) : thi.q;
                                    if (thiVar == thi.u) {
                                        return;
                                    }
                                    if (thiVar == thi.t) {
                                        break;
                                    }
                                } else if ((K.u & 262144) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var6 = ((sz3) K).H;
                                    int i3 = 0;
                                    K = K;
                                    h4aVar2 = h4aVar2;
                                    while (rr9Var6 != null) {
                                        if ((rr9Var6.u & 262144) != 0) {
                                            i3++;
                                            h4aVar2 = h4aVar2;
                                            if (i3 == 1) {
                                                K = rr9Var6;
                                            } else {
                                                if (h4aVar2 == 0) {
                                                    h4aVar2 = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar2.b(K);
                                                    K = 0;
                                                }
                                                h4aVar2.b(rr9Var6);
                                            }
                                        }
                                        rr9Var6 = rr9Var6.x;
                                        K = K;
                                        h4aVar2 = h4aVar2;
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar2);
                            }
                        }
                        rr9Var5 = rr9Var5.x;
                    }
                }
            }
            rn3.p(h4aVar, rr9Var4);
        }
    }

    public static final int L0(int i2, int i3, String str) {
        while (i3 > i2 && jn4.P(str.charAt(i3 - 1))) {
            i3--;
        }
        return i3;
    }

    public static int M(String str, byte[] bArr, int i2, int i3) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length - i2 > i3) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i2, bytes.length);
        return i2 + bytes.length;
    }

    public static final int M0(int i2, int i3, String str) {
        while (i2 < i3 && jn4.P(str.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    public static String N0(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static final void O(yb3 yb3Var) {
        u97 u97Var = (u97) yb3Var.R(akd.H);
        if (u97Var != null && !u97Var.c()) {
            throw u97Var.z();
        }
    }

    public static final double P(double d2) {
        return d2 >= 0.04045d ? Math.pow((d2 * 0.9478672985781991d) + 0.05213270142180095d, 2.4d) : d2 * 0.07739938080495357d;
    }

    public static final void Q(bjd bjdVar, String str) {
        jjd jjdVarF0 = bjdVar.f0(str);
        try {
            jjdVarF0.Z();
            bv3.l(jjdVarF0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static final float R(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / 3)) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final gqd S(int i2, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((gqd) arrayList.get(i3)).a() == i2) {
                return (gqd) arrayList.get(i3);
            }
        }
        return null;
    }

    public static final uhi T(rr9 rr9Var, Object obj) {
        aca acaVar;
        if (!rr9Var.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var2 = rr9Var.q.w;
        ci7 ci7VarS = rn3.S(rr9Var);
        while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 262144) != 0) {
                while (rr9Var2 != null) {
                    if ((rr9Var2.u & 262144) != 0) {
                        rr9 rr9VarK = rr9Var2;
                        h4a h4aVar = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof uhi) {
                                uhi uhiVar = (uhi) rr9VarK;
                                if (obj.equals(uhiVar.v())) {
                                    return uhiVar;
                                }
                            }
                            if ((rr9VarK.u & 262144) != 0 && (rr9VarK instanceof sz3)) {
                                int i2 = 0;
                                for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if ((rr9Var3.u & 262144) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            rr9VarK = rr9Var3;
                                        } else {
                                            if (h4aVar == null) {
                                                h4aVar = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar.b(rr9Var3);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar);
                        }
                    }
                    rr9Var2 = rr9Var2.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var2 = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
        return null;
    }

    public static ln3 U(byte[] bArr) {
        bArr.getClass();
        if (bArr.length > 10240) {
            ds.r("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        }
        if (bArr.length == 0) {
            return ln3.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byte[] bArr2 = new byte[2];
            byteArrayInputStream.read(bArr2);
            int i2 = 0;
            boolean z = bArr2[0] == -84 && bArr2[1] == -19;
            byteArrayInputStream.reset();
            if (z) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i3 = objectInputStream.readInt();
                    while (i2 < i3) {
                        linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        i2++;
                    }
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(objectInputStream, th);
                        throw th2;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    short s = dataInputStream.readShort();
                    if (s == -21521) {
                        short s2 = dataInputStream.readShort();
                        if (s2 != 1) {
                            w46.h(bjb.C(s2, "Unsupported version number: "));
                        }
                    } else {
                        w46.h(bjb.C(s, "Magic number doesn't match: "));
                    }
                    int i4 = dataInputStream.readInt();
                    while (i2 < i4) {
                        linkedHashMap.put(dataInputStream.readUTF(), V(dataInputStream, dataInputStream.readByte()));
                        i2++;
                    }
                    dataInputStream.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        nal.g(dataInputStream, th3);
                        throw th4;
                    }
                }
            }
        } catch (IOException e2) {
            df8.e().d(sp3.a, "Error in Data#fromByteArray: ", e2);
        } catch (ClassNotFoundException e3) {
            df8.e().d(sp3.a, "Error in Data#fromByteArray: ", e3);
        }
        return new ln3(linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    public static final Serializable V(DataInputStream dataInputStream, byte b2) throws IOException {
        if (b2 == 0) {
            return null;
        }
        if (b2 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b2 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b2 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b2 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b2 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b2 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b2 == 7) {
            return dataInputStream.readUTF();
        }
        int i2 = 0;
        if (b2 == 8) {
            int i3 = dataInputStream.readInt();
            ?? r0 = new Boolean[i3];
            while (i2 < i3) {
                r0[i2] = Boolean.valueOf(dataInputStream.readBoolean());
                i2++;
            }
            return r0;
        }
        if (b2 == 9) {
            int i4 = dataInputStream.readInt();
            ?? r1 = new Byte[i4];
            while (i2 < i4) {
                r1[i2] = Byte.valueOf(dataInputStream.readByte());
                i2++;
            }
            return r1;
        }
        if (b2 == 10) {
            int i5 = dataInputStream.readInt();
            ?? r2 = new Integer[i5];
            while (i2 < i5) {
                r2[i2] = Integer.valueOf(dataInputStream.readInt());
                i2++;
            }
            return r2;
        }
        if (b2 == 11) {
            int i6 = dataInputStream.readInt();
            ?? r3 = new Long[i6];
            while (i2 < i6) {
                r3[i2] = Long.valueOf(dataInputStream.readLong());
                i2++;
            }
            return r3;
        }
        if (b2 == 12) {
            int i7 = dataInputStream.readInt();
            ?? r4 = new Float[i7];
            while (i2 < i7) {
                r4[i2] = Float.valueOf(dataInputStream.readFloat());
                i2++;
            }
            return r4;
        }
        if (b2 == 13) {
            int i8 = dataInputStream.readInt();
            ?? r5 = new Double[i8];
            while (i2 < i8) {
                r5[i2] = Double.valueOf(dataInputStream.readDouble());
                i2++;
            }
            return r5;
        }
        if (b2 != 14) {
            ds.r(bjb.C(b2, "Unsupported type "));
            return null;
        }
        int i9 = dataInputStream.readInt();
        ?? r6 = new String[i9];
        while (i2 < i9) {
            String utf = dataInputStream.readUTF();
            if (e77.i(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r6[i2] = utf;
            i2++;
        }
        return r6;
    }

    public static final float W(float f2, float f3, float f4, int i2) {
        double d2;
        double dB0 = B0(f2, f3, f4, i2, b);
        if (dB0 >= 0.0031308049535603718d) {
            dB0 = Math.pow(dB0, 0.4166666666666667d) - 0.05213270142180095d;
            d2 = 0.9478672985781991d;
        } else {
            d2 = 0.07739938080495357d;
        }
        return (float) (dB0 / d2);
    }

    public static final u97 X(yb3 yb3Var) {
        u97 u97Var = (u97) yb3Var.R(akd.H);
        if (u97Var != null) {
            return u97Var;
        }
        qp3.i("Current context doesn't contain Job in it: ", yb3Var);
        return null;
    }

    public static final u4h Y(w7e w7eVar) {
        gt5 gt5Var;
        ArrayList arrayList = new ArrayList();
        k8e k8eVar = u7e.a;
        k4 k4Var = (k4) ayc.G(w7eVar, u7e.a);
        if (k4Var == null || (gt5Var = (gt5) k4Var.b) == null || !((Boolean) gt5Var.j(arrayList)).booleanValue()) {
            return null;
        }
        return (u4h) ql2.M0(arrayList);
    }

    public static final sr9 Z(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new cj1(gt5Var));
    }

    public static final void a(e84 e84Var, mx6 mx6Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-1447944450);
        int i3 = i2 | (uu5Var.e(e84Var.ordinal()) ? 4 : 2) | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(439172119, new vh((Object) mx6Var, (Object) e84Var, (Object) gt5Var, (Object) et5Var, (byte) 14), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 24, i2, (Object) e84Var, (Object) mx6Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static sr9 a0(sr9 sr9Var, float f2, float f3, float f4, float f5, float f6, fje fjeVar, boolean z, int i2) {
        return sr9Var.K(new k56((i2 & 1) != 0 ? 1.0f : f2, (i2 & 2) != 0 ? 1.0f : f3, (i2 & 4) != 0 ? 1.0f : f4, (i2 & 32) != 0 ? 0.0f : f5, (i2 & 256) != 0 ? 0.0f : f6, v7h.I(0.5f, 0.5f), (i2 & 2048) != 0 ? qt.e : fjeVar, (i2 & 4096) != 0 ? false : z, og7.a));
    }

    public static final void b(cyf cyfVar, sr9 sr9Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        cyf cyfVar2;
        uu5 uu5Var2;
        cyfVar.getClass();
        uu5Var.k0(1236606533);
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 = i2 | 48;
        } else {
            i4 = (uu5Var.g(sr9Var) ? 32 : 16) | i2;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            if (i5 != 0) {
                sr9Var = pr9.q;
            }
            sr9 sr9Var2 = sr9Var;
            cyfVar2 = cyfVar;
            uu5Var2 = uu5Var;
            rn3.m(cyfVar2, sr9Var2, e9e.a, uu5Var2, 390 | (i4 & 112), 0);
            sr9Var = sr9Var2;
        } else {
            cyfVar2 = cyfVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qy1(cyfVar2, sr9Var, i2, i3);
        }
    }

    public static final float b0(float f2) {
        float f3;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        float f4 = iFloatToRawIntBits < 0 ? -1.0f : 1.0f;
        int i2 = ((iFloatToRawIntBits >>> 23) & 255) - 112;
        int i3 = 8388607 & iFloatToRawIntBits;
        if (i2 >= 31) {
            return f2;
        }
        if (i2 > 0) {
            int i4 = (i2 << 10) | (i3 >> 13);
            if ((iFloatToRawIntBits & 4096) != 0) {
                i4++;
            }
            return (((i4 & 1023) / 1024.0f) + 1.0f) * f4 * ((float) Math.pow(2.0d, (i4 >> 10) - 15));
        }
        if (i2 < -10) {
            f3 = 0.0f;
        } else {
            int i5 = (i3 | 8388608) >> (1 - i2);
            if ((i5 & 4096) != 0) {
                i5 += 8192;
            }
            f4 *= i5 >> 13;
            f3 = 5.9604645E-8f;
        }
        return f4 * f3;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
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
    public static final void c(ggc ggcVar, ut5 ut5Var, uu5 uu5Var, int i2) {
        nwi nwiVar;
        boolean z;
        f0d f0dVarW;
        uu5Var.k0(-149765515);
        b57 b57Var = uu5Var.x;
        scb scbVarM = uu5Var.m();
        uu5Var.e0(201, g13.b);
        Object objT = uu5Var.T();
        if (e77.i(objT, a13.a)) {
            nwiVar = null;
        } else {
            objT.getClass();
            nwiVar = (nwi) objT;
        }
        egc egcVar = ggcVar.a;
        nwi nwiVarC = egcVar.c(ggcVar, nwiVar);
        boolean zEquals = nwiVarC.equals(nwiVar);
        if (!zEquals) {
            uu5Var.t0(nwiVarC);
        }
        if (!uu5Var.T) {
            yuf yufVar = uu5Var.H;
            Object objB = yufVar.b(yufVar.b, yufVar.g);
            objB.getClass();
            scb scbVar = (scb) objB;
            if (!(uu5Var.G() && zEquals) && (ggcVar.g || !scbVarM.containsKey(egcVar))) {
                scbVarM = scbVarM.j(egcVar, nwiVarC);
            } else if ((zEquals && !uu5Var.w) || !uu5Var.w) {
                scbVarM = scbVar;
            }
            if (uu5Var.y || scbVar != scbVarM) {
                z = true;
            }
            if (z && !uu5Var.T) {
                uu5Var.R(scbVarM);
            }
            b57Var.c(uu5Var.w ? 1 : 0);
            uu5Var.w = z;
            uu5Var.L = scbVarM;
            uu5Var.c0(202, 0, g13.c, scbVarM);
            ut5Var.p(uu5Var, Integer.valueOf((i2 >> 3) & 14));
            uu5Var.r(false);
            uu5Var.r(false);
            uu5Var.w = b57Var.b() != 0;
            uu5Var.L = null;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yy2((Object) ggcVar, (Object) ut5Var, i2, (byte) 2);
            }
        }
        if (ggcVar.g || !scbVarM.containsKey(egcVar)) {
            scbVarM = scbVarM.j(egcVar, nwiVarC);
        }
        uu5Var.K = true;
        z = false;
        if (z) {
            uu5Var.R(scbVarM);
        }
        b57Var.c(uu5Var.w ? 1 : 0);
        uu5Var.w = z;
        uu5Var.L = scbVarM;
        uu5Var.c0(202, 0, g13.c, scbVarM);
        ut5Var.p(uu5Var, Integer.valueOf((i2 >> 3) & 14));
        uu5Var.r(false);
        uu5Var.r(false);
        uu5Var.w = b57Var.b() != 0;
        uu5Var.L = null;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yy2((Object) ggcVar, (Object) ut5Var, i2, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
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
    public static final void d(ggc[] ggcVarArr, ut5 ut5Var, uu5 uu5Var, int i2) {
        scb scbVarS0;
        boolean z;
        f0d f0dVarW;
        uu5Var.k0(415205898);
        b57 b57Var = uu5Var.x;
        scb scbVarM = uu5Var.m();
        uu5Var.e0(201, g13.b);
        byte b2 = 1;
        if (uu5Var.T) {
            scbVarS0 = uu5Var.s0(scbVarM, e9e.J(ggcVarArr, scbVarM, scb.v));
            uu5Var.K = true;
        } else {
            yuf yufVar = uu5Var.H;
            Object objH = yufVar.h(yufVar.g, 0);
            objH.getClass();
            scb scbVar = (scb) objH;
            yuf yufVar2 = uu5Var.H;
            Object objH2 = yufVar2.h(yufVar2.g, 1);
            objH2.getClass();
            scb scbVar2 = (scb) objH2;
            scb scbVarJ = e9e.J(ggcVarArr, scbVarM, scbVar2);
            if (!uu5Var.G() || uu5Var.y || !scbVar2.equals(scbVarJ)) {
                scbVarS0 = uu5Var.s0(scbVarM, scbVarJ);
                if (uu5Var.y || !e77.i(scbVarS0, scbVar)) {
                    z = true;
                }
                if (z && !uu5Var.T) {
                    uu5Var.R(scbVarS0);
                }
                b57Var.c(uu5Var.w ? 1 : 0);
                uu5Var.w = z;
                uu5Var.L = scbVarS0;
                uu5Var.c0(202, 0, g13.c, scbVarS0);
                ut5Var.p(uu5Var, Integer.valueOf((i2 >> 3) & 14));
                uu5Var.r(false);
                uu5Var.r(false);
                uu5Var.w = b57Var.b() != 0;
                uu5Var.L = null;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yy2(ggcVarArr, ut5Var, i2, b2);
                }
            }
            uu5Var.l = uu5Var.H.s() + uu5Var.l;
            scbVarS0 = scbVar;
        }
        z = false;
        if (z) {
            uu5Var.R(scbVarS0);
        }
        b57Var.c(uu5Var.w ? 1 : 0);
        uu5Var.w = z;
        uu5Var.L = scbVarS0;
        uu5Var.c0(202, 0, g13.c, scbVarS0);
        ut5Var.p(uu5Var, Integer.valueOf((i2 >> 3) & 14));
        uu5Var.r(false);
        uu5Var.r(false);
        uu5Var.w = b57Var.b() != 0;
        uu5Var.L = null;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yy2(ggcVarArr, ut5Var, i2, b2);
        }
    }

    public static final long d0(long j2) {
        if (j2 < 0) {
            xw2 xw2Var = uk4.t;
            return uk4.v;
        }
        xw2 xw2Var2 = uk4.t;
        return uk4.u;
    }

    public static final void e(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, yr6 yr6Var, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        sr9 sr9Var2;
        boolean z2;
        fje fjeVar2;
        sr9 sr9Var3;
        int i5;
        boolean z3;
        uu5Var.k0(947208840);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i7 = i4 | 384;
        if ((i2 & 3072) == 0) {
            i7 = i4 | 1408;
        }
        if ((i2 & 24576) == 0) {
            i7 |= uu5Var.g(yr6Var) ? 16384 : 8192;
        }
        int i8 = i7 | 196608;
        if ((1572864 & i2) == 0) {
            i8 |= uu5Var.i(cz2Var) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i8 & 1, (599187 & i8) != 599186)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                if (i6 != 0) {
                    sr9Var = pr9.q;
                }
                fjeVar = kje.b(6, uu5Var);
                sr9Var3 = sr9Var;
                i5 = i8 & (-7169);
                z3 = true;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                i5 = i8 & (-7169);
                z3 = z;
            }
            fje fjeVar3 = fjeVar;
            uu5Var.s();
            int i9 = (i5 & 14) | 196608 | (i5 & 112) | (i5 & 896) | (57344 & i5);
            int i10 = i5 << 3;
            r(et5Var, sr9Var3, z3, fjeVar3, yr6Var, cz2Var, uu5Var, i9 | (3670016 & i10) | (i10 & 29360128));
            fjeVar2 = fjeVar3;
            z2 = z3;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z2 = z;
            fjeVar2 = fjeVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bh2(et5Var, sr9Var2, z2, fjeVar2, yr6Var, cz2Var, i2, i3);
        }
    }

    public static md4 e0(u97 u97Var, x97 x97Var) {
        return u97Var instanceof da7 ? ((da7) u97Var).e0(true, x97Var) : u97Var.M(x97Var.m(), new un(x97Var, (byte) 24), true);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void f(mx6 mx6Var, mx6 mx6Var2, boolean z, gt5 gt5Var, et5 et5Var, boolean z2, uu5 uu5Var, int i2, int i3) {
        boolean z3;
        boolean z4;
        boolean z5;
        f0d f0dVarW;
        boolean z6;
        boolean z7;
        Object objT;
        Object objZ;
        mx6Var.getClass();
        mx6Var2.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1315719648);
        int i4 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        int i5 = i3 & 32;
        if (i5 == 0) {
            if ((i2 & 196608) == 0) {
                z3 = z2;
                i4 |= uu5Var.h(z3) ? 131072 : 65536;
            }
            if ((74899 & i4) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                if (i5 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                z7 = (i4 & 112) == 32;
                objT = uu5Var.T();
                if (z7 || objT == a13.a) {
                    if (z6) {
                        objZ = mx6Var2;
                    } else {
                        objZ = dr4.Z(mx6Var2);
                    }
                    objT = tl8.B(objZ);
                    uu5Var.t0(objT);
                }
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(268215719, new hc5((e4a) objT, z6, z, gt5Var, et5Var, mx6Var, ual.d0(R.string.filter_state_included, uu5Var), ual.d0(R.string.filter_state_excluded, uu5Var)), uu5Var), uu5Var, 12582918, 126);
                z5 = z6;
            } else {
                uu5Var.b0();
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new jc5(mx6Var, mx6Var2, z, gt5Var, et5Var, z5, i2, i3);
            }
        }
        i4 |= 196608;
        z3 = z2;
        if ((74899 & i4) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i4 & 1, z4)) {
            if (i5 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if ((i4 & 112) == 32) {
            }
            objT = uu5Var.T();
            if (z7) {
                if (z6) {
                    objZ = mx6Var2;
                } else {
                    objZ = dr4.Z(mx6Var2);
                }
                objT = tl8.B(objZ);
                uu5Var.t0(objT);
            } else {
                if (z6) {
                    objZ = mx6Var2;
                } else {
                    objZ = dr4.Z(mx6Var2);
                }
                objT = tl8.B(objZ);
                uu5Var.t0(objT);
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(268215719, new hc5((e4a) objT, z6, z, gt5Var, et5Var, mx6Var, ual.d0(R.string.filter_state_included, uu5Var), ual.d0(R.string.filter_state_excluded, uu5Var)), uu5Var), uu5Var, 12582918, 126);
            z5 = z6;
        } else {
            uu5Var.b0();
            z5 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jc5(mx6Var, mx6Var2, z, gt5Var, et5Var, z5, i2, i3);
        }
    }

    public static final boolean f0(yb3 yb3Var) {
        u97 u97Var = (u97) yb3Var.R(akd.H);
        if (u97Var != null) {
            return u97Var.c();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0176  */
    /* JADX WARN: Code duplicated, block: B:104:0x0185  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:56:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x0121  */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    /* JADX WARN: Code duplicated, block: B:96:0x013f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0144  */
    public static final void g(final et5 et5Var, sr9 sr9Var, boolean z, yr6 yr6Var, c3a c3aVar, fje fjeVar, final ut5 ut5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        boolean z2;
        int i6;
        yr6 yr6Var2;
        int i7;
        c3a c3aVar2;
        int i8;
        ut5 ut5Var2;
        boolean z3;
        final sr9 sr9Var3;
        final boolean z4;
        final yr6 yr6Var3;
        final c3a c3aVar3;
        final fje fjeVar2;
        f0d f0dVarW;
        int i9;
        sr9 sr9Var4;
        boolean z5;
        fje fjeVarB;
        int i10;
        sr9 sr9Var5;
        boolean z6;
        long j2;
        cn2 cn2Var;
        yr6 yr6Var4;
        yr6 yr6VarA;
        int i11;
        uu5Var.k0(1413012038);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        yr6Var2 = yr6Var;
                        int i13 = uu5Var.g(yr6Var2) ? 2048 : 1024;
                        i4 |= i13;
                    } else {
                        yr6Var2 = yr6Var;
                    }
                    i4 |= i13;
                } else {
                    yr6Var2 = yr6Var;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        c3aVar2 = c3aVar;
                        if (uu5Var.g(c3aVar2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= 65536;
                    }
                    if ((1572864 & i2) == 0) {
                        ut5Var2 = ut5Var;
                        if (uu5Var.i(ut5Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    } else {
                        ut5Var2 = ut5Var;
                    }
                    if ((599187 & i4) != 599186) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i4 & 1, z3)) {
                        uu5Var.d0();
                        i9 = -458753;
                        if ((i2 & 1) != 0 || uu5Var.D()) {
                            if (i12 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            z5 = i5 == 0 ? z2 : true;
                            if ((i3 & 8) != 0) {
                                j2 = ((wl2) uu5Var.k(a73.a)).a;
                                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                                yr6Var4 = cn2Var.h0;
                                if (yr6Var4 == null) {
                                    yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                    cn2Var.h0 = yr6VarA;
                                } else {
                                    yr6VarA = yr6Var4;
                                }
                                if (!ili.a(yr6VarA.b, j2)) {
                                    yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                                }
                                i4 &= -7169;
                                yr6Var2 = yr6VarA;
                            } else {
                                i9 = -458753;
                                z5 = z5;
                            }
                            if (i7 != 0) {
                                c3aVar2 = null;
                            }
                            fjeVarB = kje.b(6, uu5Var);
                            yr6Var3 = yr6Var2;
                            i10 = i4 & i9;
                            sr9Var5 = sr9Var4;
                            z6 = z5;
                        } else {
                            uu5Var.b0();
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                            }
                            z6 = z2;
                            yr6Var3 = yr6Var2;
                            i10 = i4 & (-458753);
                            sr9Var5 = sr9Var2;
                            fjeVarB = fjeVar;
                        }
                        c3aVar3 = c3aVar2;
                        uu5Var.s();
                        int i14 = i10 << 3;
                        h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i14 & 112) | (i10 & 896) | (57344 & i14) | (i14 & 458752) | (i10 & 3670016));
                        fjeVar2 = fjeVarB;
                        z4 = z6;
                        sr9Var3 = sr9Var5;
                    } else {
                        uu5Var.b0();
                        sr9Var3 = sr9Var2;
                        z4 = z2;
                        yr6Var3 = yr6Var2;
                        c3aVar3 = c3aVar2;
                        fjeVar2 = fjeVar;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: zr6
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                c3aVar2 = c3aVar;
                if ((196608 & i2) == 0) {
                    i4 |= 65536;
                }
                if ((1572864 & i2) == 0) {
                    ut5Var2 = ut5Var;
                    if (uu5Var.i(ut5Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                } else {
                    ut5Var2 = ut5Var;
                }
                if ((599187 & i4) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i4 & 1, z3)) {
                    uu5Var.d0();
                    i9 = -458753;
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 8) != 0) {
                            j2 = ((wl2) uu5Var.k(a73.a)).a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            yr6Var4 = cn2Var.h0;
                            if (yr6Var4 == null) {
                                yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                cn2Var.h0 = yr6VarA;
                            } else {
                                yr6VarA = yr6Var4;
                            }
                            if (!ili.a(yr6VarA.b, j2)) {
                                yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                            }
                            i4 &= -7169;
                            yr6Var2 = yr6VarA;
                        } else {
                            i9 = -458753;
                            z5 = z5;
                        }
                        if (i7 != 0) {
                            c3aVar2 = null;
                        }
                        fjeVarB = kje.b(6, uu5Var);
                        yr6Var3 = yr6Var2;
                        i10 = i4 & i9;
                        sr9Var5 = sr9Var4;
                        z6 = z5;
                    } else {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 8) != 0) {
                            j2 = ((wl2) uu5Var.k(a73.a)).a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            yr6Var4 = cn2Var.h0;
                            if (yr6Var4 == null) {
                                yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                cn2Var.h0 = yr6VarA;
                            } else {
                                yr6VarA = yr6Var4;
                            }
                            if (!ili.a(yr6VarA.b, j2)) {
                                yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                            }
                            i4 &= -7169;
                            yr6Var2 = yr6VarA;
                        } else {
                            i9 = -458753;
                            z5 = z5;
                        }
                        if (i7 != 0) {
                            c3aVar2 = null;
                        }
                        fjeVarB = kje.b(6, uu5Var);
                        yr6Var3 = yr6Var2;
                        i10 = i4 & i9;
                        sr9Var5 = sr9Var4;
                        z6 = z5;
                    }
                    c3aVar3 = c3aVar2;
                    uu5Var.s();
                    int i15 = i10 << 3;
                    h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i15 & 112) | (i10 & 896) | (57344 & i15) | (i15 & 458752) | (i10 & 3670016));
                    fjeVar2 = fjeVarB;
                    z4 = z6;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                    yr6Var3 = yr6Var2;
                    c3aVar3 = c3aVar2;
                    fjeVar2 = fjeVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zr6
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 384;
            z2 = z;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    yr6Var2 = yr6Var;
                    if (uu5Var.g(yr6Var2)) {
                    }
                    i4 |= i13;
                } else {
                    yr6Var2 = yr6Var;
                }
                i4 |= i13;
            } else {
                yr6Var2 = yr6Var;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    c3aVar2 = c3aVar;
                    if (uu5Var.g(c3aVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    i4 |= 65536;
                }
                if ((1572864 & i2) == 0) {
                    ut5Var2 = ut5Var;
                    if (uu5Var.i(ut5Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                } else {
                    ut5Var2 = ut5Var;
                }
                if ((599187 & i4) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i4 & 1, z3)) {
                    uu5Var.d0();
                    i9 = -458753;
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 8) != 0) {
                            j2 = ((wl2) uu5Var.k(a73.a)).a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            yr6Var4 = cn2Var.h0;
                            if (yr6Var4 == null) {
                                yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                cn2Var.h0 = yr6VarA;
                            } else {
                                yr6VarA = yr6Var4;
                            }
                            if (!ili.a(yr6VarA.b, j2)) {
                                yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                            }
                            i4 &= -7169;
                            yr6Var2 = yr6VarA;
                        } else {
                            i9 = -458753;
                            z5 = z5;
                        }
                        if (i7 != 0) {
                            c3aVar2 = null;
                        }
                        fjeVarB = kje.b(6, uu5Var);
                        yr6Var3 = yr6Var2;
                        i10 = i4 & i9;
                        sr9Var5 = sr9Var4;
                        z6 = z5;
                    } else {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 8) != 0) {
                            j2 = ((wl2) uu5Var.k(a73.a)).a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            yr6Var4 = cn2Var.h0;
                            if (yr6Var4 == null) {
                                yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                cn2Var.h0 = yr6VarA;
                            } else {
                                yr6VarA = yr6Var4;
                            }
                            if (!ili.a(yr6VarA.b, j2)) {
                                yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                            }
                            i4 &= -7169;
                            yr6Var2 = yr6VarA;
                        } else {
                            i9 = -458753;
                            z5 = z5;
                        }
                        if (i7 != 0) {
                            c3aVar2 = null;
                        }
                        fjeVarB = kje.b(6, uu5Var);
                        yr6Var3 = yr6Var2;
                        i10 = i4 & i9;
                        sr9Var5 = sr9Var4;
                        z6 = z5;
                    }
                    c3aVar3 = c3aVar2;
                    uu5Var.s();
                    int i16 = i10 << 3;
                    h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i16 & 112) | (i10 & 896) | (57344 & i16) | (i16 & 458752) | (i10 & 3670016));
                    fjeVar2 = fjeVarB;
                    z4 = z6;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                    yr6Var3 = yr6Var2;
                    c3aVar3 = c3aVar2;
                    fjeVar2 = fjeVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zr6
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            c3aVar2 = c3aVar;
            if ((196608 & i2) == 0) {
                i4 |= 65536;
            }
            if ((1572864 & i2) == 0) {
                ut5Var2 = ut5Var;
                if (uu5Var.i(ut5Var2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            } else {
                ut5Var2 = ut5Var;
            }
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i4 & 1, z3)) {
                uu5Var.d0();
                i9 = -458753;
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 8) != 0) {
                        j2 = ((wl2) uu5Var.k(a73.a)).a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        yr6Var4 = cn2Var.h0;
                        if (yr6Var4 == null) {
                            yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                            cn2Var.h0 = yr6VarA;
                        } else {
                            yr6VarA = yr6Var4;
                        }
                        if (!ili.a(yr6VarA.b, j2)) {
                            yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                        }
                        i4 &= -7169;
                        yr6Var2 = yr6VarA;
                    } else {
                        i9 = -458753;
                        z5 = z5;
                    }
                    if (i7 != 0) {
                        c3aVar2 = null;
                    }
                    fjeVarB = kje.b(6, uu5Var);
                    yr6Var3 = yr6Var2;
                    i10 = i4 & i9;
                    sr9Var5 = sr9Var4;
                    z6 = z5;
                } else {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 8) != 0) {
                        j2 = ((wl2) uu5Var.k(a73.a)).a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        yr6Var4 = cn2Var.h0;
                        if (yr6Var4 == null) {
                            yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                            cn2Var.h0 = yr6VarA;
                        } else {
                            yr6VarA = yr6Var4;
                        }
                        if (!ili.a(yr6VarA.b, j2)) {
                            yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                        }
                        i4 &= -7169;
                        yr6Var2 = yr6VarA;
                    } else {
                        i9 = -458753;
                        z5 = z5;
                    }
                    if (i7 != 0) {
                        c3aVar2 = null;
                    }
                    fjeVarB = kje.b(6, uu5Var);
                    yr6Var3 = yr6Var2;
                    i10 = i4 & i9;
                    sr9Var5 = sr9Var4;
                    z6 = z5;
                }
                c3aVar3 = c3aVar2;
                uu5Var.s();
                int i17 = i10 << 3;
                h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i17 & 112) | (i10 & 896) | (57344 & i17) | (i17 & 458752) | (i10 & 3670016));
                fjeVar2 = fjeVarB;
                z4 = z6;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z4 = z2;
                yr6Var3 = yr6Var2;
                c3aVar3 = c3aVar2;
                fjeVar2 = fjeVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zr6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 48;
        sr9Var2 = sr9Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    yr6Var2 = yr6Var;
                    if (uu5Var.g(yr6Var2)) {
                    }
                    i4 |= i13;
                } else {
                    yr6Var2 = yr6Var;
                }
                i4 |= i13;
            } else {
                yr6Var2 = yr6Var;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    c3aVar2 = c3aVar;
                    if (uu5Var.g(c3aVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    i4 |= 65536;
                }
                if ((1572864 & i2) == 0) {
                    ut5Var2 = ut5Var;
                    if (uu5Var.i(ut5Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                } else {
                    ut5Var2 = ut5Var;
                }
                if ((599187 & i4) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i4 & 1, z3)) {
                    uu5Var.d0();
                    i9 = -458753;
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 8) != 0) {
                            j2 = ((wl2) uu5Var.k(a73.a)).a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            yr6Var4 = cn2Var.h0;
                            if (yr6Var4 == null) {
                                yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                cn2Var.h0 = yr6VarA;
                            } else {
                                yr6VarA = yr6Var4;
                            }
                            if (!ili.a(yr6VarA.b, j2)) {
                                yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                            }
                            i4 &= -7169;
                            yr6Var2 = yr6VarA;
                        } else {
                            i9 = -458753;
                            z5 = z5;
                        }
                        if (i7 != 0) {
                            c3aVar2 = null;
                        }
                        fjeVarB = kje.b(6, uu5Var);
                        yr6Var3 = yr6Var2;
                        i10 = i4 & i9;
                        sr9Var5 = sr9Var4;
                        z6 = z5;
                    } else {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 8) != 0) {
                            j2 = ((wl2) uu5Var.k(a73.a)).a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            yr6Var4 = cn2Var.h0;
                            if (yr6Var4 == null) {
                                yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                                cn2Var.h0 = yr6VarA;
                            } else {
                                yr6VarA = yr6Var4;
                            }
                            if (!ili.a(yr6VarA.b, j2)) {
                                yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                            }
                            i4 &= -7169;
                            yr6Var2 = yr6VarA;
                        } else {
                            i9 = -458753;
                            z5 = z5;
                        }
                        if (i7 != 0) {
                            c3aVar2 = null;
                        }
                        fjeVarB = kje.b(6, uu5Var);
                        yr6Var3 = yr6Var2;
                        i10 = i4 & i9;
                        sr9Var5 = sr9Var4;
                        z6 = z5;
                    }
                    c3aVar3 = c3aVar2;
                    uu5Var.s();
                    int i18 = i10 << 3;
                    h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i18 & 112) | (i10 & 896) | (57344 & i18) | (i18 & 458752) | (i10 & 3670016));
                    fjeVar2 = fjeVarB;
                    z4 = z6;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                    yr6Var3 = yr6Var2;
                    c3aVar3 = c3aVar2;
                    fjeVar2 = fjeVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zr6
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            c3aVar2 = c3aVar;
            if ((196608 & i2) == 0) {
                i4 |= 65536;
            }
            if ((1572864 & i2) == 0) {
                ut5Var2 = ut5Var;
                if (uu5Var.i(ut5Var2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            } else {
                ut5Var2 = ut5Var;
            }
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i4 & 1, z3)) {
                uu5Var.d0();
                i9 = -458753;
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 8) != 0) {
                        j2 = ((wl2) uu5Var.k(a73.a)).a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        yr6Var4 = cn2Var.h0;
                        if (yr6Var4 == null) {
                            yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                            cn2Var.h0 = yr6VarA;
                        } else {
                            yr6VarA = yr6Var4;
                        }
                        if (!ili.a(yr6VarA.b, j2)) {
                            yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                        }
                        i4 &= -7169;
                        yr6Var2 = yr6VarA;
                    } else {
                        i9 = -458753;
                        z5 = z5;
                    }
                    if (i7 != 0) {
                        c3aVar2 = null;
                    }
                    fjeVarB = kje.b(6, uu5Var);
                    yr6Var3 = yr6Var2;
                    i10 = i4 & i9;
                    sr9Var5 = sr9Var4;
                    z6 = z5;
                } else {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 8) != 0) {
                        j2 = ((wl2) uu5Var.k(a73.a)).a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        yr6Var4 = cn2Var.h0;
                        if (yr6Var4 == null) {
                            yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                            cn2Var.h0 = yr6VarA;
                        } else {
                            yr6VarA = yr6Var4;
                        }
                        if (!ili.a(yr6VarA.b, j2)) {
                            yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                        }
                        i4 &= -7169;
                        yr6Var2 = yr6VarA;
                    } else {
                        i9 = -458753;
                        z5 = z5;
                    }
                    if (i7 != 0) {
                        c3aVar2 = null;
                    }
                    fjeVarB = kje.b(6, uu5Var);
                    yr6Var3 = yr6Var2;
                    i10 = i4 & i9;
                    sr9Var5 = sr9Var4;
                    z6 = z5;
                }
                c3aVar3 = c3aVar2;
                uu5Var.s();
                int i19 = i10 << 3;
                h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i19 & 112) | (i10 & 896) | (57344 & i19) | (i19 & 458752) | (i10 & 3670016));
                fjeVar2 = fjeVarB;
                z4 = z6;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z4 = z2;
                yr6Var3 = yr6Var2;
                c3aVar3 = c3aVar2;
                fjeVar2 = fjeVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zr6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                yr6Var2 = yr6Var;
                if (uu5Var.g(yr6Var2)) {
                }
                i4 |= i13;
            } else {
                yr6Var2 = yr6Var;
            }
            i4 |= i13;
        } else {
            yr6Var2 = yr6Var;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                c3aVar2 = c3aVar;
                if (uu5Var.g(c3aVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((196608 & i2) == 0) {
                i4 |= 65536;
            }
            if ((1572864 & i2) == 0) {
                ut5Var2 = ut5Var;
                if (uu5Var.i(ut5Var2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            } else {
                ut5Var2 = ut5Var;
            }
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i4 & 1, z3)) {
                uu5Var.d0();
                i9 = -458753;
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 8) != 0) {
                        j2 = ((wl2) uu5Var.k(a73.a)).a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        yr6Var4 = cn2Var.h0;
                        if (yr6Var4 == null) {
                            yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                            cn2Var.h0 = yr6VarA;
                        } else {
                            yr6VarA = yr6Var4;
                        }
                        if (!ili.a(yr6VarA.b, j2)) {
                            yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                        }
                        i4 &= -7169;
                        yr6Var2 = yr6VarA;
                    } else {
                        i9 = -458753;
                        z5 = z5;
                    }
                    if (i7 != 0) {
                        c3aVar2 = null;
                    }
                    fjeVarB = kje.b(6, uu5Var);
                    yr6Var3 = yr6Var2;
                    i10 = i4 & i9;
                    sr9Var5 = sr9Var4;
                    z6 = z5;
                } else {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 8) != 0) {
                        j2 = ((wl2) uu5Var.k(a73.a)).a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        yr6Var4 = cn2Var.h0;
                        if (yr6Var4 == null) {
                            yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                            cn2Var.h0 = yr6VarA;
                        } else {
                            yr6VarA = yr6Var4;
                        }
                        if (!ili.a(yr6VarA.b, j2)) {
                            yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                        }
                        i4 &= -7169;
                        yr6Var2 = yr6VarA;
                    } else {
                        i9 = -458753;
                        z5 = z5;
                    }
                    if (i7 != 0) {
                        c3aVar2 = null;
                    }
                    fjeVarB = kje.b(6, uu5Var);
                    yr6Var3 = yr6Var2;
                    i10 = i4 & i9;
                    sr9Var5 = sr9Var4;
                    z6 = z5;
                }
                c3aVar3 = c3aVar2;
                uu5Var.s();
                int i110 = i10 << 3;
                h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i110 & 112) | (i10 & 896) | (57344 & i110) | (i110 & 458752) | (i10 & 3670016));
                fjeVar2 = fjeVarB;
                z4 = z6;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z4 = z2;
                yr6Var3 = yr6Var2;
                c3aVar3 = c3aVar2;
                fjeVar2 = fjeVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zr6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 24576;
        c3aVar2 = c3aVar;
        if ((196608 & i2) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i2) == 0) {
            ut5Var2 = ut5Var;
            if (uu5Var.i(ut5Var2)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i4 |= i11;
        } else {
            ut5Var2 = ut5Var;
        }
        if ((599187 & i4) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i4 & 1, z3)) {
            uu5Var.d0();
            i9 = -458753;
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 8) != 0) {
                    j2 = ((wl2) uu5Var.k(a73.a)).a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    yr6Var4 = cn2Var.h0;
                    if (yr6Var4 == null) {
                        yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                        cn2Var.h0 = yr6VarA;
                    } else {
                        yr6VarA = yr6Var4;
                    }
                    if (!ili.a(yr6VarA.b, j2)) {
                        yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                    }
                    i4 &= -7169;
                    yr6Var2 = yr6VarA;
                } else {
                    i9 = -458753;
                    z5 = z5;
                }
                if (i7 != 0) {
                    c3aVar2 = null;
                }
                fjeVarB = kje.b(6, uu5Var);
                yr6Var3 = yr6Var2;
                i10 = i4 & i9;
                sr9Var5 = sr9Var4;
                z6 = z5;
            } else {
                if (i12 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 8) != 0) {
                    j2 = ((wl2) uu5Var.k(a73.a)).a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    yr6Var4 = cn2Var.h0;
                    if (yr6Var4 == null) {
                        yr6VarA = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
                        cn2Var.h0 = yr6VarA;
                    } else {
                        yr6VarA = yr6Var4;
                    }
                    if (!ili.a(yr6VarA.b, j2)) {
                        yr6VarA = yr6VarA.a(yr6VarA.a, j2, yr6VarA.c, wl2.c(0.38f, j2));
                    }
                    i4 &= -7169;
                    yr6Var2 = yr6VarA;
                } else {
                    i9 = -458753;
                    z5 = z5;
                }
                if (i7 != 0) {
                    c3aVar2 = null;
                }
                fjeVarB = kje.b(6, uu5Var);
                yr6Var3 = yr6Var2;
                i10 = i4 & i9;
                sr9Var5 = sr9Var4;
                z6 = z5;
            }
            c3aVar3 = c3aVar2;
            uu5Var.s();
            int i111 = i10 << 3;
            h(sr9Var5, et5Var, z6, fjeVarB, yr6Var3, c3aVar3, ut5Var2, uu5Var, ((i10 >> 3) & 14) | (i111 & 112) | (i10 & 896) | (57344 & i111) | (i111 & 458752) | (i10 & 3670016));
            fjeVar2 = fjeVarB;
            z4 = z6;
            sr9Var3 = sr9Var5;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            z4 = z2;
            yr6Var3 = yr6Var2;
            c3aVar3 = c3aVar2;
            fjeVar2 = fjeVar;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: zr6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ick.g(et5Var, sr9Var3, z4, yr6Var3, c3aVar3, fjeVar2, ut5Var, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0031  */
    /* JADX WARN: Code duplicated, block: B:26:0x003b  */
    public static boolean g0(obd obdVar, bad badVar) {
        String strB;
        badVar.getClass();
        int i2 = obdVar.v;
        if (i2 != 200 && i2 != 410 && i2 != 414 && i2 != 501 && i2 != 203 && i2 != 204) {
            if (i2 == 307) {
                strB = obdVar.x.b("Expires");
                if (strB == null) {
                    strB = null;
                }
                if (strB == null && obdVar.c().c == -1 && !obdVar.c().f && !obdVar.c().e) {
                    return false;
                }
            } else if (i2 != 308 && i2 != 404 && i2 != 405) {
                switch (i2) {
                    case 300:
                    case 301:
                        break;
                    case 302:
                        strB = obdVar.x.b("Expires");
                        if (strB == null) {
                            strB = null;
                        }
                        if (strB == null) {
                            return false;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        if (obdVar.c().b) {
            return false;
        }
        iu1 iu1VarK0 = badVar.f;
        if (iu1VarK0 == null) {
            int i3 = iu1.n;
            iu1VarK0 = leg.K0(badVar.c);
            badVar.f = iu1VarK0;
        }
        return !iu1VarK0.b;
    }

    public static final void h(final sr9 sr9Var, final et5 et5Var, final boolean z, final fje fjeVar, final yr6 yr6Var, final c3a c3aVar, final ut5 ut5Var, uu5 uu5Var, final int i2) {
        int i3;
        c3a c3aVar2;
        uu5Var.k0(-1134296466);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.g(fjeVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.g(yr6Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.g(c3aVar) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 1048576 : 524288;
        }
        int i4 = i3;
        if (uu5Var.Y(i4 & 1, (599187 & i4) != 599186)) {
            if (c3aVar == null) {
                uu5Var.i0(976976045);
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar2 = (c3a) objT;
                uu5Var.r(false);
            } else {
                uu5Var.i0(862798698);
                uu5Var.r(false);
                c3aVar2 = c3aVar;
            }
            yk6 yk6Var = x57.a;
            sr9 sr9VarK = sr9Var.K(lm9.q);
            long jG = ayc.g(40.0f, 40.0f);
            sr9 sr9VarM = v7h.M(ayc.p(v76.w(dtk.g(ttf.q(sr9VarK, ff4.b(jG), ff4.a(jG)), fjeVar), z ? yr6Var.a : yr6Var.c, fjeVar), c3aVar2, sfd.a(false, 0.0f, 0L, fjeVar, 247), z, null, new hgd(0), et5Var, 8));
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarM);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            c(lra.j(z ? yr6Var.b : yr6Var.d, a73.a), ut5Var, uu5Var, 8 | ((i4 >> 15) & 112));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: as6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ick.h(sr9Var, et5Var, z, fjeVar, yr6Var, c3aVar, ut5Var, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final a4g h0(a4g a4gVar, a4g a4gVar2, float f2) {
        float[] fArrQ0 = q0(a4gVar);
        float[] fArrQ1 = q0(a4gVar2);
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = b0((fArrQ1[i2] * f2) + ((1.0f - f2) * fArrQ0[i2]));
        }
        float fT = zsk.t(fArr[0], 0.0f, 1.0f);
        float fT2 = zsk.t(fArr[1], -0.5f, 0.5f);
        float fT3 = zsk.t(fArr[2], -0.5f, 0.5f);
        float[] fArr2 = f;
        float fB0 = B0(fT, fT2, fT3, 0, fArr2);
        float f3 = fB0 * fB0 * fB0;
        float fB1 = B0(fT, fT2, fT3, 1, fArr2);
        float f4 = fB1 * fB1 * fB1;
        float fB2 = B0(fT, fT2, fT3, 2, fArr2);
        float f5 = fB2 * fB2 * fB2;
        float[] fArr3 = e;
        float fB3 = B0(f3, f4, f5, 0, fArr3);
        float fB4 = B0(f3, f4, f5, 1, fArr3);
        float fB5 = B0(f3, f4, f5, 2, fArr3);
        return new a4g(B(W(fB3, fB4, fB5, 0)) / 255.0f, B(W(fB3, fB4, fB5, 1)) / 255.0f, B(W(fB3, fB4, fB5, 2)) / 255.0f);
    }

    public static w97 i() {
        return new w97(null);
    }

    public static final String i0(e84 e84Var, uu5 uu5Var) {
        int i2;
        int i3;
        e84Var.getClass();
        switch (e84Var.ordinal()) {
            case 0:
                i2 = R.string.movie_type_trending;
                i3 = -1247652406;
                break;
            case 1:
                i2 = R.string.movie_type_popular;
                i3 = -1247649911;
                break;
            case 2:
                i2 = R.string.movie_type_anticipated;
                i3 = -1247647315;
                break;
            case 3:
                i2 = R.string.movie_type_top_rated;
                i3 = -1247644661;
                break;
            case 4:
                i2 = R.string.movie_type_premieres;
                i3 = -1247642069;
                break;
            case 5:
                i2 = R.string.movie_type_hidden_gems;
                i3 = -1247639411;
                break;
            case 6:
                i2 = R.string.anime_type_movies;
                i3 = -1247636664;
                break;
            case 7:
                i2 = R.string.anime_type_ovas;
                i3 = -1247634330;
                break;
            default:
                throw q8k.g(-1247653331, uu5Var, false);
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final void j(la4 la4Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        la4 la4Var2;
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1664980240);
        int i3 = i2 | (uu5Var.e(la4Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            la4Var2 = la4Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1361723497, new qa0((Object) la4Var2, gt5Var, et5Var, (byte) 10), uu5Var), uu5Var, 12582918, 126);
        } else {
            la4Var2 = la4Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(la4Var2, gt5Var, et5Var, i2, (byte) 15);
        }
    }

    public static final String j0(la4 la4Var, uu5 uu5Var) {
        int i2;
        int i3;
        la4Var.getClass();
        int iOrdinal = la4Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.list_filter_all;
            i3 = 134312438;
        } else if (iOrdinal == 1) {
            i2 = R.string.list_filter_official;
            i3 = 134315003;
        } else {
            if (iOrdinal != 2) {
                throw q8k.g(134311122, uu5Var, false);
            }
            i2 = R.string.list_filter_personal;
            i3 = 134317723;
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final void k(ma4 ma4Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        ma4 ma4Var2;
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(345956508);
        int i3 = i2 | (uu5Var.e(ma4Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            ma4Var2 = ma4Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1282971997, new qa0((Object) ma4Var2, gt5Var, et5Var, (byte) 9), uu5Var), uu5Var, 12582918, 126);
        } else {
            ma4Var2 = ma4Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(ma4Var2, gt5Var, et5Var, i2, (byte) 14);
        }
    }

    public static final String k0(ma4 ma4Var, uu5 uu5Var) {
        int i2;
        int i3;
        ma4Var.getClass();
        int iOrdinal = ma4Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.movie_type_trending;
            i3 = -617228800;
        } else {
            if (iOrdinal != 1) {
                throw q8k.g(-617230299, uu5Var, false);
            }
            i2 = R.string.movie_type_popular;
            i3 = -617226209;
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final void l(na4 na4Var, mx6 mx6Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1031800190);
        int i3 = i2 | (uu5Var.e(na4Var.ordinal()) ? 4 : 2) | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1376050537, new vh((Object) mx6Var, (Object) na4Var, (Object) gt5Var, (Object) et5Var, (byte) 15), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 25, i2, (Object) na4Var, (Object) mx6Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final String l0(na4 na4Var, uu5 uu5Var) {
        int i2;
        int i3;
        na4Var.getClass();
        switch (na4Var.ordinal()) {
            case 0:
                i2 = R.string.movie_type_trending;
                i3 = 30411142;
                break;
            case 1:
                i2 = R.string.movie_type_most_recent;
                i3 = 30434857;
                break;
            case 2:
                i2 = R.string.movie_type_popular;
                i3 = 30413637;
                break;
            case 3:
                i2 = R.string.movie_type_favorited;
                i3 = 30416167;
                break;
            case 4:
                i2 = R.string.movie_type_most_played;
                i3 = 30418665;
                break;
            case 5:
                i2 = R.string.movie_type_most_watched;
                i3 = 30421258;
                break;
            case 6:
                i2 = R.string.movie_type_most_collected;
                i3 = 30423948;
                break;
            case 7:
                i2 = R.string.movie_type_anticipated;
                i3 = 30426761;
                break;
            case 8:
                i2 = R.string.movie_type_box_office;
                i3 = 30429448;
                break;
            case 9:
                i2 = R.string.movie_type_recommended;
                i3 = 30432137;
                break;
            case 10:
                i2 = R.string.movie_type_top_rated;
                i3 = 30437511;
                break;
            case 11:
                i2 = R.string.movie_type_premieres;
                i3 = 30440103;
                break;
            case 12:
                i2 = R.string.movie_type_hidden_gems;
                i3 = 30442761;
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                i2 = R.string.movie_type_quick_watches;
                i3 = 30445547;
                break;
            default:
                throw q8k.g(30410736, uu5Var, false);
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final void m(mx6 mx6Var, String str, boolean z, mx6 mx6Var2, boolean z2, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-929206396);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.g(mx6Var2) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 7168;
            boolean z3 = i4 == 2048;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = tl8.B(ql2.D1(mx6Var2));
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean z4 = ((i3 & 14) == 4) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | (i4 == 2048);
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = pa4.a(mx6Var, str, z, mx6Var2);
                uu5Var.t0(objT2);
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-916823139, new wg2((Object) e4aVar, z2, (Object) gt5Var, (Object) et5Var, objT2, (byte) 3), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(mx6Var, str, z, mx6Var2, z2, gt5Var, et5Var, i2);
        }
    }

    public static final String m0(zb4 zb4Var, uu5 uu5Var) {
        int i2;
        int i3;
        zb4Var.getClass();
        switch (zb4Var.ordinal()) {
            case 0:
                i2 = R.string.movie_type_trending;
                i3 = 1265141473;
                break;
            case 1:
                i2 = R.string.movie_type_most_recent;
                i3 = 1265162276;
                break;
            case 2:
                i2 = R.string.movie_type_popular;
                i3 = 1265143936;
                break;
            case 3:
                i2 = R.string.movie_type_favorited;
                i3 = 1265146434;
                break;
            case 4:
                i2 = R.string.movie_type_most_played;
                i3 = 1265148900;
                break;
            case 5:
                i2 = R.string.movie_type_most_watched;
                i3 = 1265151461;
                break;
            case 6:
                i2 = R.string.movie_type_most_collected;
                i3 = 1265154119;
                break;
            case 7:
                i2 = R.string.movie_type_anticipated;
                i3 = 1265156900;
                break;
            case 8:
                i2 = R.string.movie_type_recommended;
                i3 = 1265159588;
                break;
            case 9:
                i2 = R.string.movie_type_top_rated;
                i3 = 1265164898;
                break;
            case 10:
                i2 = R.string.movie_type_premieres;
                i3 = 1265167458;
                break;
            case 11:
                i2 = R.string.movie_type_hidden_gems;
                i3 = 1265170084;
                break;
            case 12:
                i2 = R.string.show_type_marathon;
                i3 = 1265172672;
                break;
            default:
                throw q8k.g(1265140992, uu5Var, false);
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    /* JADX WARN: Failed to calculate best type for var: r0v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v13 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v14 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v15 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v16 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r22v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r60v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r60v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r61v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r61v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r62v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r62v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v5 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r60v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r60v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r61v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r61v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r62v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r62v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void n(defpackage.sr9 r45, defpackage.u2b r46, defpackage.s1b r47, defpackage.nyf r48, boolean r49, defpackage.vu r50, int r51, float r52, defpackage.w1b r53, defpackage.ox3 r54, defpackage.gt5 r55, defpackage.qg1 r56, defpackage.akd r57, defpackage.nx3 r58, defpackage.cz2 r59, defpackage.uu5 r60, int r61, int r62) {
        /*
            Method dump skipped, instruction units count: 1229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ick.n(sr9, u2b, s1b, nyf, boolean, vu, int, float, w1b, ox3, gt5, qg1, akd, nx3, cz2, uu5, int, int):void");
    }

    public static final String n0(jqf jqfVar, uu5 uu5Var) {
        int i2;
        int i3;
        jqfVar.getClass();
        int iOrdinal = jqfVar.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.simkl_trending_window_today;
            i3 = 1107651482;
        } else if (iOrdinal == 1) {
            i2 = R.string.simkl_trending_window_week;
            i3 = 1107654201;
        } else {
            if (iOrdinal != 2) {
                throw q8k.g(1107650197, uu5Var, false);
            }
            i2 = R.string.simkl_trending_window_month;
            i3 = 1107656922;
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final void o(zb4 zb4Var, mx6 mx6Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1739629494);
        int i3 = i2 | (uu5Var.e(zb4Var.ordinal()) ? 4 : 2) | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-95276273, new vh((Object) mx6Var, (Object) zb4Var, (Object) gt5Var, (Object) et5Var, (byte) 17), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 27, i2, (Object) zb4Var, (Object) mx6Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final float o0(a4g a4gVar) {
        return zsk.t((float) ((P(a4gVar.c) * 0.0722d) + (P(a4gVar.b) * 0.7152d) + (P(a4gVar.a) * 0.2126d)), 0.0f, 1.0f);
    }

    public static final void p(jqf jqfVar, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        jqf jqfVar2;
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1000559647);
        int i3 = i2 | (uu5Var.e(jqfVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            jqfVar2 = jqfVar;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(31127782, new qa0((Object) jqfVar2, gt5Var, et5Var, (byte) 8), uu5Var), uu5Var, 12582918, 126);
        } else {
            jqfVar2 = jqfVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(jqfVar2, gt5Var, et5Var, i2, (byte) 13);
        }
    }

    public static final String p0(String str, uu5 uu5Var) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != -800020059) {
            if (iHashCode != 375309393) {
                if (iHashCode == 1964569124 && str.equals("Amazon")) {
                    return cg5.l(uu5Var, 751115870, R.string.filter_network_prime_video, uu5Var, false);
                }
            } else if (str.equals("USA Network")) {
                return cg5.l(uu5Var, 751118198, R.string.filter_network_usa, uu5Var, false);
            }
        } else if (str.equals("National Geographic")) {
            return cg5.l(uu5Var, 751120538, R.string.filter_network_nat_geo, uu5Var, false);
        }
        uu5Var.i0(751122420);
        uu5Var.r(false);
        return str;
    }

    public static final void q(int i2, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        uu5Var.k0(-1542240256);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            p7e.b(str, z, et5Var, null, false, null, null, null, uu5Var, i3 & 1022, 248);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mv1((byte) 1, i2, et5Var, str, z);
        }
    }

    public static final float[] q0(a4g a4gVar) {
        float fP = (float) P(a4gVar.a);
        float fP2 = (float) P(a4gVar.b);
        float fP3 = (float) P(a4gVar.c);
        float[] fArr = a;
        float fB0 = B0(fP, fP2, fP3, 0, fArr);
        float fB1 = B0(fP, fP2, fP3, 1, fArr);
        float fB2 = B0(fP, fP2, fP3, 2, fArr);
        float[] fArr2 = c;
        float fR = R(B0(fB0, fB1, fB2, 0, fArr2));
        float fR2 = R(B0(fB0, fB1, fB2, 1, fArr2));
        float fR3 = R(B0(fB0, fB1, fB2, 2, fArr2));
        float[] fArr3 = d;
        return new float[]{b0(zsk.t(B0(fR, fR2, fR3, 0, fArr3), 0.0f, 1.0f)), b0(zsk.t(B0(fR, fR2, fR3, 1, fArr3), -0.5f, 0.5f)), b0(zsk.t(B0(fR, fR2, fR3, 2, fArr3), -0.5f, 0.5f))};
    }

    public static final void r(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, yr6 yr6Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        et5 et5Var2;
        int i3;
        uu5Var.k0(-171935091);
        if ((i2 & 6) == 0) {
            et5Var2 = et5Var;
            i3 = (uu5Var.i(et5Var2) ? 4 : 2) | i2;
        } else {
            et5Var2 = et5Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.g(fjeVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.g(yr6Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.g(null) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= uu5Var.g(null) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new sp5((byte) 29);
                uu5Var.t0(objT);
            }
            int i4 = i3 & 8078;
            int i5 = i3 << 9;
            gjg.c(et5Var2, a8e.b(sr9Var, false, (gt5) objT), z, fjeVar, z ? yr6Var.a : yr6Var.c, z ? yr6Var.b : yr6Var.d, 0.0f, 0.0f, null, null, ul8.N(669231714, new gm(cz2Var, (byte) 17), uu5Var), uu5Var, i4 | (i5 & 234881024) | (i5 & 1879048192), 192);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(et5Var, sr9Var, z, fjeVar, yr6Var, cz2Var, i2);
        }
    }

    public static Map r0(String str) {
        k3b k3bVar;
        Map mapB0 = null;
        if (str != null) {
            List listM1 = xcg.m1(str, new String[]{","}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listM1.iterator();
            while (it.hasNext()) {
                String string = xcg.y1((String) it.next()).toString();
                Integer numG0 = edg.G0(10, xcg.t1(string, ':'));
                if (numG0 != null) {
                    Long lI0 = edg.I0(10, xcg.q1(':', string, ""));
                    k3bVar = new k3b(numG0, Long.valueOf(lI0 != null ? lI0.longValue() : 0L));
                } else {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    arrayList.add(k3bVar);
                }
            }
            mapB0 = jk8.b0(arrayList);
        }
        return mapB0 == null ? np4.q : mapB0;
    }

    public static final void s(int i2, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        uu5Var.k0(1155311602);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            p7e.b(str, z, et5Var, null, false, null, null, null, uu5Var, i3 & 1022, 248);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mv1((byte) 2, i2, et5Var, str, z);
        }
    }

    public static final float s0(p96 p96Var) {
        p96Var.getClass();
        if (p96Var.equals(m96.b)) {
            p96.a.getClass();
            return s0(n96.b);
        }
        if (p96Var instanceof o96) {
            return (float) Math.sqrt(0.625d);
        }
        qp3.c();
        return 0.0f;
    }

    public static final void t(mx6 mx6Var, List list, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        list.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1840582123);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = tl8.B(ql2.D1(list));
                uu5Var.t0(objT);
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1371201358, new vh((e4a) objT, (Object) mx6Var, (Object) gt5Var, (qt5) et5Var, (byte) 16), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 26, i2, (Object) mx6Var, (Object) list, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final long t0(long j2, long j3) {
        long j4 = j2 - j3;
        long j5 = (j4 ^ j2) & (~(j4 ^ j3));
        yk4 yk4Var = yk4.NANOSECONDS;
        if (j5 >= 0) {
            return bki.e0(j4, yk4Var);
        }
        yk4 yk4Var2 = yk4.MILLISECONDS;
        if (yk4Var.compareTo(yk4Var2) >= 0) {
            return uk4.k(d0(j4));
        }
        long j6 = (j2 / 1000000) - (j3 / 1000000);
        long j7 = (j2 % 1000000) - (j3 % 1000000);
        xw2 xw2Var = uk4.t;
        return uk4.h(bki.e0(j6, yk4Var2), bki.e0(j7, yk4Var));
    }

    public static final void u(ra6 ra6Var, String str, int i2, int i3, int i4) {
        if (i3 == -1) {
            int iM0 = M0(i2, i4, str);
            int iL0 = L0(iM0, i4, str);
            if (iL0 > iM0) {
                ra6Var.f(str.substring(iM0, iL0), mp4.q);
                return;
            }
            return;
        }
        int iM1 = M0(i2, i3, str);
        int iL1 = L0(iM1, i3, str);
        if (iL1 > iM1) {
            String strSubstring = str.substring(iM1, iL1);
            int iM2 = M0(i3 + 1, i4, str);
            ra6Var.i(strSubstring, str.substring(iM2, L0(iM2, i4, str)));
        }
    }

    public static final kz u0(pz pzVar, int i2) {
        Object next;
        Iterator<T> it = pzVar.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ci7) ((Map.Entry) next).getKey()).t != i2);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (kz) entry.getValue();
        }
        return null;
    }

    public static final void x(yb3 yb3Var, CancellationException cancellationException) {
        u97 u97Var = (u97) yb3Var.R(akd.H);
        if (u97Var != null) {
            u97Var.l(cancellationException);
        }
    }

    public static final Object y(u97 u97Var, ja3 ja3Var) {
        u97Var.l(null);
        Object objV = u97Var.v(ja3Var);
        return objV == jc3.q ? objV : woi.a;
    }

    public static void z(yb3 yb3Var) {
        u97 u97Var = (u97) yb3Var.R(akd.H);
        if (u97Var != null) {
            Iterator it = u97Var.p().iterator();
            while (it.hasNext()) {
                ((u97) it.next()).l(null);
            }
        }
    }

    public static final a4g z0(a4g a4gVar, a4g a4gVar2, float f2) {
        if (E(a4gVar, a4gVar2) <= f2) {
            return a4gVar;
        }
        float f3 = 0.0f;
        float f4 = 1.0f;
        for (int i2 = 0; i2 < 12; i2++) {
            float f5 = (f3 + f4) / 2.0f;
            if (E(h0(a4gVar, a4gVar2, f5), a4gVar2) <= f2) {
                f4 = f5;
            } else {
                f3 = f5;
            }
        }
        return h0(a4gVar, a4gVar2, f4);
    }

    public String I(byte[] bArr, int i2, int i3) throws p87 {
        if ((i2 | i3 | ((bArr.length - i2) - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b2 = bArr[i2];
            if (b2 < 0) {
                break;
            }
            i2++;
            cArr[i5] = (char) b2;
            i5++;
        }
        while (i2 < i4) {
            int i6 = i2 + 1;
            byte b3 = bArr[i2];
            if (b3 >= 0) {
                int i7 = i5 + 1;
                cArr[i5] = (char) b3;
                while (i6 < i4) {
                    byte b4 = bArr[i6];
                    if (b4 < 0) {
                        break;
                    }
                    i6++;
                    cArr[i7] = (char) b4;
                    i7++;
                }
                i5 = i7;
                i2 = i6;
            } else if (b3 < -32) {
                if (i6 >= i4) {
                    throw p87.a();
                }
                i2 += 2;
                byte b5 = bArr[i6];
                int i8 = i5 + 1;
                if (b3 < -62 || v7h.c0(b5)) {
                    throw p87.a();
                }
                cArr[i5] = (char) (((b3 & 31) << 6) | (b5 & 63));
                i5 = i8;
            } else {
                if (b3 >= -16) {
                    if (i6 >= i4 - 2) {
                        throw p87.a();
                    }
                    byte b6 = bArr[i6];
                    int i9 = i2 + 3;
                    byte b7 = bArr[i2 + 2];
                    i2 += 4;
                    byte b8 = bArr[i9];
                    int i10 = i5 + 1;
                    if (!v7h.c0(b6)) {
                        if ((((b6 + 112) + (b3 << 28)) >> 30) == 0 && !v7h.c0(b7) && !v7h.c0(b8)) {
                            int i11 = ((b3 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                            cArr[i5] = (char) ((i11 >>> 10) + 55232);
                            cArr[i10] = (char) ((i11 & 1023) + 56320);
                            i5 += 2;
                        }
                    }
                    throw p87.a();
                }
                if (i6 >= i4 - 1) {
                    throw p87.a();
                }
                int i12 = i2 + 2;
                byte b9 = bArr[i6];
                i2 += 3;
                byte b10 = bArr[i12];
                int i13 = i5 + 1;
                if (v7h.c0(b9) || ((b3 == -32 && b9 < -96) || ((b3 == -19 && b9 >= -96) || v7h.c0(b10)))) {
                    throw p87.a();
                }
                cArr[i5] = (char) (((b3 & 15) << 12) | ((b9 & 63) << 6) | (b10 & 63));
                i5 = i13;
            }
        }
        return new String(cArr, 0, i5);
    }

    public int L(String str, byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        char cCharAt;
        int length = str.length();
        int i6 = i2 + i3;
        int i7 = 0;
        while (i7 < length && (i5 = i7 + i2) < i6 && (cCharAt = str.charAt(i7)) < 128) {
            bArr[i5] = (byte) cCharAt;
            i7++;
        }
        if (i7 == length) {
            return i2 + length;
        }
        int i8 = i2 + i7;
        while (i7 < length) {
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < 128 && i8 < i6) {
                bArr[i8] = (byte) cCharAt2;
                i8++;
            } else if (cCharAt2 < 2048 && i8 <= i6 - 2) {
                int i9 = i8 + 1;
                bArr[i8] = (byte) ((cCharAt2 >>> 6) | 960);
                i8 += 2;
                bArr[i9] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i8 > i6 - 3) {
                    if (i8 > i6 - 4) {
                        if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i4 = i7 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i4)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        return M(str, bArr, i2, i3);
                    }
                    i7++;
                    if (i7 != str.length()) {
                        char cCharAt3 = str.charAt(i7);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i10 = i8 + 3;
                            bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i8 += 4;
                            bArr[i10] = (byte) ((codePoint & 63) | 128);
                        }
                    }
                    return M(str, bArr, i2, i3);
                }
                bArr[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i11 = i8 + 2;
                bArr[i8 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i8 += 3;
                bArr[i11] = (byte) ((cCharAt2 & '?') | 128);
            }
            i7++;
        }
        return i8;
    }

    public int N(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int iA = length;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 2048) {
                try {
                    iA += uvi.a(i2, str);
                    break;
                } catch (rvi unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            iA += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (iA >= length) {
            return iA;
        }
        vbd.k(((long) iA) + 4294967296L);
        return 0;
    }

    public abstract void c0();

    public f50 v(Context context, Looper looper, bm2 bm2Var, Object obj, f36 f36Var, g36 g36Var) {
        return w(context, looper, bm2Var, obj, (xhk) f36Var, (xhk) g36Var);
    }

    public f50 w(Context context, Looper looper, bm2 bm2Var, Object obj, xhk xhkVar, xhk xhkVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public abstract void w0(boolean z);

    public abstract void x0();

    public abstract void y0();

    public void v0(boolean z) {
    }
}
