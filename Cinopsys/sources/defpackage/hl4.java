package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class hl4 {
    public static final cyk b;
    public static final iyk d;
    public static Boolean e = null;
    public static String f = null;
    public static boolean g = false;
    public static int h = -1;
    public static Boolean i;
    public static ncl m;
    public static cdl n;
    public final Context a;
    public static final ThreadLocal j = new ThreadLocal();
    public static final ty k = new ty((byte) 3);
    public static final iyk l = new iyk(3);
    public static final gyk c = new gyk((byte) 14);

    static {
        byte b2 = 14;
        b = new cyk(b2);
        d = new iyk(b2);
    }

    public hl4(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (dtk.i(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260 A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:102:0x026a  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:143:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:148:0x030d A[Catch: all -> 0x037c, TryCatch #10 {all -> 0x037c, blocks: (B:5:0x0042, B:9:0x00b1, B:14:0x00b9, B:17:0x00bf, B:29:0x00e8, B:119:0x0284, B:120:0x028e, B:132:0x02a3, B:134:0x02cb, B:136:0x02db, B:146:0x0305, B:147:0x030c, B:123:0x0292, B:126:0x0296, B:127:0x029d, B:148:0x030d, B:149:0x032d, B:150:0x032e, B:151:0x037b), top: B:172:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x00bf A[Catch: all -> 0x037c, TRY_LEAVE, TryCatch #10 {all -> 0x037c, blocks: (B:5:0x0042, B:9:0x00b1, B:14:0x00b9, B:17:0x00bf, B:29:0x00e8, B:119:0x0284, B:120:0x028e, B:132:0x02a3, B:134:0x02cb, B:136:0x02db, B:146:0x0305, B:147:0x030c, B:123:0x0292, B:126:0x0296, B:127:0x029d, B:148:0x030d, B:149:0x032d, B:150:0x032e, B:151:0x037b), top: B:172:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:21:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:24:0x00de  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3 A[Catch: all -> 0x0274, TryCatch #4 {all -> 0x0274, blocks: (B:32:0x00ed, B:34:0x00f3, B:35:0x00f5), top: B:164:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ff A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0132 A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01af A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ee A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01f5 A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fd A[Catch: all -> 0x0281, dl4 -> 0x028f, RemoteException -> 0x0293, TRY_LEAVE, TryCatch #11 {RemoteException -> 0x0293, dl4 -> 0x028f, all -> 0x0281, blocks: (B:31:0x00ec, B:37:0x00f8, B:39:0x00ff, B:40:0x012c, B:44:0x0132, B:46:0x013a, B:48:0x013e, B:49:0x014a, B:56:0x0155, B:58:0x0180, B:60:0x0188, B:61:0x018f, B:62:0x0196, B:57:0x016b, B:64:0x0198, B:70:0x01a7, B:71:0x01ae, B:72:0x01af, B:73:0x01b6, B:75:0x01b8, B:78:0x01bb, B:80:0x01ee, B:82:0x01f5, B:84:0x01fd), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0210 A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:92:0x022f A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0245 A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:96:0x024e A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0256 A[Catch: all -> 0x0279, dl4 -> 0x027b, RemoteException -> 0x027d, TryCatch #10 {RemoteException -> 0x027d, dl4 -> 0x027b, all -> 0x0279, blocks: (B:86:0x0201, B:93:0x023f, B:95:0x0245, B:96:0x024e, B:97:0x0255, B:87:0x0210, B:88:0x0219, B:91:0x021e, B:92:0x022f, B:98:0x0256, B:99:0x025f, B:100:0x0260, B:101:0x0269, B:108:0x0278), top: B:173:0x00ec }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r30v0, types: [gl4] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static hl4 c(Context context, gl4 gl4Var, String str) throws dl4 {
        int i2;
        hl4 hl4Var;
        ty tyVar;
        Cursor cursor;
        int i3;
        Boolean bool;
        ncl nclVarH;
        int iN;
        vr6 vr6VarJ;
        Object objG;
        gal galVar;
        cdl cdlVar;
        gal galVar2;
        boolean z;
        vr6 vr6VarJ2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new dl4("null application Context");
        }
        ThreadLocal threadLocal = j;
        gal galVar3 = (gal) threadLocal.get();
        gal galVar4 = new gal();
        threadLocal.set(galVar4);
        ty tyVar2 = k;
        Long l2 = (Long) tyVar2.get();
        long jLongValue = l2.longValue();
        try {
            tyVar2.set(Long.valueOf(SystemClock.uptimeMillis()));
            fl4 fl4VarD = gl4Var.d(context, str, l);
            ?? r6 = fl4VarD.a;
            int i4 = fl4VarD.b;
            ?? sb = new StringBuilder(str.length() + 26 + String.valueOf((int) r6).length() + 19 + str.length() + 1 + String.valueOf(i4).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(r6);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            Log.i("DynamiteModule", sb.toString());
            int i5 = fl4VarD.c;
            if (i5 != 0) {
                if (i5 != -1) {
                    if (i5 == 1 || fl4VarD.b != 0) {
                        if (i5 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            hl4 hl4Var2 = new hl4(applicationContext);
                            if (jLongValue == 0) {
                                tyVar2.remove();
                            } else {
                                tyVar2.set(l2);
                            }
                            cursor2 = galVar4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(galVar3);
                            return hl4Var2;
                        }
                        if (i5 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i5);
                            throw new dl4(sb2.toString());
                        }
                        try {
                            try {
                                i3 = fl4VarD.b;
                                try {
                                    try {
                                        try {
                                            synchronized (hl4.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new dl4("Remote loading disabled");
                                                    }
                                                    bool = e;
                                                    if (bool != null) {
                                                        throw new dl4("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i3);
                                                        Log.i("DynamiteModule", sb3.toString());
                                                        synchronized (hl4.class) {
                                                            try {
                                                                cdlVar = n;
                                                            } catch (Throwable th) {
                                                                throw th;
                                                            }
                                                        }
                                                        if (cdlVar != null) {
                                                            throw new dl4("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        galVar2 = (gal) threadLocal.get();
                                                        if (galVar2 != null || galVar2.a == null) {
                                                            throw new dl4("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = galVar2.a;
                                                        new uka(null);
                                                        synchronized (hl4.class) {
                                                            try {
                                                                z = h >= 2;
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                        }
                                                        if (z) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            vr6VarJ2 = cdlVar.K(new uka(applicationContext2), str, i3, new uka(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            vr6VarJ2 = cdlVar.J(new uka(applicationContext2), str, i3, new uka(cursor3));
                                                        }
                                                        Context context2 = (Context) uka.g(vr6VarJ2);
                                                        if (context2 == null) {
                                                            throw new dl4("Failed to get module context");
                                                        }
                                                        hl4Var = new hl4(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i3);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        nclVarH = h(context);
                                                        if (nclVarH != null) {
                                                            throw new dl4("Failed to create IDynamiteLoader.");
                                                        }
                                                        iN = nclVarH.N();
                                                        if (iN >= 3) {
                                                            galVar = (gal) threadLocal.get();
                                                            if (galVar != null) {
                                                                throw new dl4("No cached result cursor holder");
                                                            }
                                                            vr6VarJ = nclVarH.P(new uka(context), str, i3, new uka(galVar.a));
                                                        } else if (iN == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            vr6VarJ = nclVarH.L(new uka(context), str, i3);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            vr6VarJ = nclVarH.J(new uka(context), str, i3);
                                                        }
                                                        objG = uka.g(vr6VarJ);
                                                        if (objG != null) {
                                                            throw new dl4("Failed to load remote module.");
                                                        }
                                                        hl4Var = new hl4((Context) objG);
                                                    }
                                                    tyVar = k;
                                                    if (jLongValue == 0) {
                                                        tyVar.remove();
                                                    } else {
                                                        tyVar.set(l2);
                                                    }
                                                    cursor = galVar4.a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    j.set(galVar3);
                                                    return hl4Var;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (RemoteException e2) {
                                        e = e2;
                                        throw new dl4("Failed to load remote module.", e);
                                    } catch (dl4 e3) {
                                        throw e3;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r6 = context;
                                        hz1.z(r6, th);
                                        throw new dl4("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e4) {
                                    e = e4;
                                    throw new dl4("Failed to load remote module.", e);
                                } catch (dl4 e5) {
                                    throw e5;
                                } catch (Throwable th6) {
                                    th = th6;
                                    hz1.z(r6, th);
                                    throw new dl4("Failed to load remote module.", th);
                                }
                            } catch (dl4 e6) {
                                e = e6;
                                r6 = context;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i2 = fl4VarD.a;
                                if (i2 != 0 || gl4Var.d(r6, str, new xx6(i2, (byte) 4)).c != -1) {
                                    throw new dl4("Remote load failed. No local fallback found.", e);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                hl4Var = new hl4(applicationContext);
                            }
                        } catch (dl4 e7) {
                            e = e7;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i2 = fl4VarD.a;
                            if (i2 != 0) {
                            }
                            throw new dl4("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (fl4VarD.a != 0) {
                    i5 = -1;
                    if (i5 == 1) {
                    }
                    if (i5 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        hl4 hl4Var3 = new hl4(applicationContext);
                        if (jLongValue == 0) {
                            tyVar2.remove();
                        } else {
                            tyVar2.set(l2);
                        }
                        cursor2 = galVar4.a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(galVar3);
                        return hl4Var3;
                    }
                    if (i5 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i5).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i5);
                        throw new dl4(sb7.toString());
                    }
                    i3 = fl4VarD.b;
                    synchronized (hl4.class) {
                        if (e(context)) {
                            throw new dl4("Remote loading disabled");
                        }
                        bool = e;
                        if (bool != null) {
                            throw new dl4("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i3);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (hl4.class) {
                                cdlVar = n;
                                if (cdlVar != null) {
                                    throw new dl4("DynamiteLoaderV2 was not cached.");
                                }
                                galVar2 = (gal) threadLocal.get();
                                if (galVar2 != null) {
                                }
                                throw new dl4("No result cursor");
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i3);
                        Log.i("DynamiteModule", sb9.toString());
                        nclVarH = h(context);
                        if (nclVarH != null) {
                            throw new dl4("Failed to create IDynamiteLoader.");
                        }
                        iN = nclVarH.N();
                        if (iN >= 3) {
                            galVar = (gal) threadLocal.get();
                            if (galVar != null) {
                                throw new dl4("No cached result cursor holder");
                            }
                            vr6VarJ = nclVarH.P(new uka(context), str, i3, new uka(galVar.a));
                        } else if (iN == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            vr6VarJ = nclVarH.L(new uka(context), str, i3);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            vr6VarJ = nclVarH.J(new uka(context), str, i3);
                        }
                        objG = uka.g(vr6VarJ);
                        if (objG != null) {
                            throw new dl4("Failed to load remote module.");
                        }
                        hl4Var = new hl4((Context) objG);
                        tyVar = k;
                        if (jLongValue == 0) {
                            tyVar.remove();
                        } else {
                            tyVar.set(l2);
                        }
                        cursor = galVar4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        j.set(galVar3);
                        return hl4Var;
                    }
                }
            }
            int i6 = fl4VarD.a;
            int i7 = fl4VarD.b;
            StringBuilder sb10 = new StringBuilder(str.length() + 46 + String.valueOf(i6).length() + 23 + String.valueOf(i7).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i6);
            sb10.append(" and remote version is ");
            sb10.append(i7);
            sb10.append(".");
            throw new dl4(sb10.toString());
        } catch (Throwable th7) {
            ty tyVar3 = k;
            if (jLongValue == 0) {
                tyVar3.remove();
            } else {
                tyVar3.set(l2);
            }
            Cursor cursor4 = galVar4.a;
            if (cursor4 != null) {
                cursor4.close();
            }
            j.set(galVar3);
            throw th7;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:139:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9 A[Catch: all -> 0x00b6, TryCatch #9 {all -> 0x00b6, blocks: (B:10:0x002b, B:12:0x0037, B:45:0x00b2, B:15:0x003d, B:17:0x0043, B:19:0x0049, B:22:0x004c, B:24:0x0050, B:26:0x0058, B:28:0x0060, B:30:0x0066, B:32:0x006c, B:34:0x0072, B:35:0x0083, B:36:0x0091, B:37:0x0099, B:40:0x009c, B:43:0x009f, B:44:0x00a9, B:16:0x0040), top: B:134:0x002b, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:0x0179 A[Catch: all -> 0x0186, RemoteException -> 0x018a, TRY_ENTER, TRY_LEAVE, TryCatch #13 {RemoteException -> 0x018a, all -> 0x0186, blocks: (B:78:0x0152, B:80:0x0158, B:82:0x015e, B:84:0x0166, B:86:0x016a, B:94:0x0179), top: B:142:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0182 A[Catch: all -> 0x01f0, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x01f0, blocks: (B:4:0x0006, B:59:0x00e0, B:61:0x00e6, B:67:0x0110, B:92:0x0173, B:96:0x0182, B:117:0x01e7, B:118:0x01ea, B:112:0x01de, B:65:0x00ed, B:120:0x01ec, B:5:0x0007, B:8:0x000e, B:9:0x002a, B:57:0x00dd, B:20:0x004a, B:38:0x009a, B:41:0x009d, B:48:0x00b5, B:58:0x00df, B:56:0x00bd), top: B:133:0x0006, inners: #3, #4 }] */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (hl4.class) {
                Boolean bool = e;
                boolean z2 = true;
                Cursor cursor2 = null;
                int iK = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (dl4 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = f;
                                                if (str2 == null || str2.isEmpty()) {
                                                    return iF;
                                                }
                                                ClassLoader classLoaderI = dtk.I();
                                                if (classLoaderI == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        cl4.b();
                                                        String str3 = f;
                                                        ual.p(str3);
                                                        classLoaderI = cl4.a(ClassLoader.getSystemClassLoader(), str3);
                                                    } else {
                                                        String str4 = f;
                                                        ual.p(str4);
                                                        classLoaderI = new nwk(ClassLoader.getSystemClassLoader(), str4);
                                                    }
                                                }
                                                g(classLoaderI);
                                                declaredField.set(null, classLoaderI);
                                                e = bool2;
                                                return iF;
                                            } catch (dl4 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (dl4 e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                ncl nclVarH = h(context);
                try {
                    if (nclVarH != null) {
                        try {
                            int iN = nclVarH.N();
                            if (iN >= 3) {
                                ThreadLocal threadLocal = j;
                                gal galVar = (gal) threadLocal.get();
                                if (galVar == null || (cursor = galVar.a) == null) {
                                    Cursor cursor3 = (Cursor) uka.g(nclVarH.O(new uka(context), str, z, ((Long) k.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                if (i2 > 0) {
                                                    gal galVar2 = (gal) threadLocal.get();
                                                    if (galVar2 == null || galVar2.a != null) {
                                                        z2 = false;
                                                    } else {
                                                        galVar2.a = cursor3;
                                                    }
                                                    cursor2 = z2 ? null : cursor3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iK = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor2 = cursor3;
                                            String message2 = remoteException.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iK = cursor.getInt(0);
                                }
                            } else if (iN == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iK = nclVarH.M(new uka(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iK = nclVarH.K(new uka(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    }
                    return iK;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            hz1.z(context, th5);
            throw th5;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(i)) {
            return true;
        }
        boolean z = false;
        if (i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (e36.b.b(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                g = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0130 A[PHI: r3
      0x0130: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:57:0x00ec, B:80:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } else {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                } else {
                    matrixCursor = null;
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i4 = matrixCursor.getInt(0);
                            if (i4 > 0) {
                                synchronized (hl4.class) {
                                    f = matrixCursor.getString(2);
                                    int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        h = matrixCursor.getInt(columnIndex);
                                    }
                                    int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        z3 = matrixCursor.getInt(columnIndex2) != 0;
                                        g = z3;
                                    } else {
                                        z3 = false;
                                    }
                                }
                                gal galVar = (gal) j.get();
                                if (galVar == null || galVar.a != null) {
                                    z4 = false;
                                } else {
                                    galVar.a = matrixCursor;
                                }
                                z5 = z3;
                                matrixCursor2 = z4 ? null : matrixCursor;
                            }
                            if (z2 && z5) {
                                throw new dl4("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i4;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof dl4) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new dl4(sb.toString(), exc);
                    } catch (Throwable th5) {
                        th = th5;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new dl4("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                exc = e3;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static void g(ClassLoader classLoader) throws dl4 {
        try {
            cdl cdlVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                cdlVar = iInterfaceQueryLocalInterface instanceof cdl ? (cdl) iInterfaceQueryLocalInterface : new cdl(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", (byte) 0);
            }
            n = cdlVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new dl4("Failed to instantiate dynamite loader", e2);
        }
    }

    public static ncl h(Context context) {
        ncl nclVar;
        synchronized (hl4.class) {
            ncl nclVar2 = m;
            if (nclVar2 != null) {
                return nclVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    nclVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    nclVar = iInterfaceQueryLocalInterface instanceof ncl ? (ncl) iInterfaceQueryLocalInterface : new ncl(iBinder);
                }
                if (nclVar != null) {
                    m = nclVar;
                    return nclVar;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws dl4 {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new dl4("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
