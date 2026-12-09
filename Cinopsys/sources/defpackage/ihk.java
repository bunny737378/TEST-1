package defpackage;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ihk {
    public static final cz2 A;
    public static final cz2 B;
    public static final cz2 C;
    public static final cz2 D;
    public static final cz2 E;
    public static final cz2 F;
    public static final cz2 G;
    public static final cz2 H;
    public static final cz2 I;
    public static final cz2 J;
    public static final cz2 K;
    public static final cz2 L;
    public static final cz2 M;
    public static final cz2 N;
    public static final cz2 O;
    public static final cz2 P;
    public static final cz2 Q;
    public static final cz2 R;
    public static final cz2 S;
    public static final cz2 T;
    public static final cz2 U;
    public static final cz2 V;
    public static final cz2 W;
    public static final cz2 X;
    public static final cz2 Y;
    public static final float[] Z;
    public static final Object a = new Object();
    public static final float[] a0;
    public static final fgc b;
    public static final float[] b0;
    public static final cz2 c;
    public static final double[][] c0;
    public static final cz2 d;
    public static final double[][] d0;
    public static final cz2 e;
    public static final double[] e0;
    public static final cz2 f;
    public static final double[] f0;
    public static final cz2 g;
    public static final vm4 g0;
    public static final cz2 h;
    public static final StackTraceElement[] h0;
    public static final cz2 i;
    public static final Object i0;
    public static final cz2 j;
    public static Method j0;
    public static final cz2 k;
    public static boolean k0;
    public static final cz2 l;
    public static final cz2 m;
    public static final cz2 n;
    public static final cz2 o;
    public static final cz2 p;
    public static final cz2 q;
    public static final cz2 r;
    public static final cz2 s;
    public static final cz2 t;
    public static final cz2 u;
    public static final cz2 v;
    public static final cz2 w;
    public static final cz2 x;
    public static final cz2 y;
    public static final cz2 z;

    static {
        byte b2 = 22;
        b = new fgc(new q10(b2));
        byte b3 = 9;
        byte b4 = 0;
        c = new cz2(-647470647, false, new j5(b3));
        d = new cz2(-759614164, false, new oo2(b3));
        byte b5 = 13;
        new cz2(911585487, false, new oo2(b5));
        byte b6 = 14;
        e = new cz2(267137079, false, new oo2(b6));
        new cz2(759698998, false, new ez2((byte) 26));
        f = new cz2(486633673, false, new ez2((byte) 27));
        byte b7 = 2;
        g = new cz2(-548065350, false, new fz2(b7));
        h = new cz2(-1825223271, false, new gz2(b6));
        byte b8 = 15;
        i = new cz2(216465388, false, new gz2(b8));
        j = new cz2(-651240371, false, new fz2(b5));
        k = new cz2(2140271697, false, new fz2(b6));
        l = new cz2(1385821251, false, new fz2(b8));
        byte b9 = 21;
        m = new cz2(209961231, false, new fz2(b9));
        n = new cz2(-1864059571, false, new fz2(b2));
        byte b10 = 28;
        o = new cz2(1528970088, false, new gz2(b10));
        byte b11 = 23;
        p = new cz2(391694480, false, new fz2(b11));
        byte b12 = 24;
        q = new cz2(-1682326322, false, new fz2(b12));
        byte b13 = 29;
        r = new cz2(1710703337, false, new gz2(b13));
        s = new cz2(673692936, false, new lz2(b4));
        t = new cz2(-1110084009, false, new fz2(b10));
        new cz2(-1702423527, false, new lz2(b3));
        new cz2(2037129151, false, new lz2((byte) 10));
        new cz2(-146191610, false, new lz2((byte) 11));
        new cz2(-680737500, false, new lz2((byte) 12));
        new cz2(-769591088, false, new lz2(b5));
        byte b14 = 8;
        new cz2(-218913018, false, new lz2(b14));
        byte b15 = 16;
        u = new cz2(-707819708, false, new lz2(b15));
        v = new cz2(485562333, false, new nz2(b7));
        byte b16 = 1;
        w = new cz2(-479160692, false, new oz2(b16));
        x = new cz2(988223599, false, new kz2(b7));
        y = new cz2(2123755704, false, new oz2(b12));
        z = new cz2(323213954, false, new oz2((byte) 25));
        A = new cz2(-666716181, false, new kz2((byte) 3));
        byte b17 = 4;
        B = new cz2(925398620, false, new kz2(b17));
        C = new cz2(-221285204, false, new rz2((byte) 6));
        D = new cz2(524149780, false, new rz2(b5));
        E = new cz2(1198750899, false, new pz2(b8));
        F = new cz2(-1838322243, false, new pz2(b13));
        G = new cz2(1593096761, false, new uz2(b4));
        H = new cz2(-1202867265, false, new uz2(b16));
        byte b18 = 19;
        I = new cz2(-1841859476, false, new rz2(b18));
        byte b19 = 20;
        J = new cz2(451512810, false, new rz2(b19));
        K = new cz2(1719379016, false, new uz2(b7));
        L = new cz2(946909563, false, new uz2((byte) 7));
        M = new cz2(-1319530064, false, new uz2(b14));
        N = new cz2(818433429, false, new uz2(b3));
        O = new cz2(108900665, false, new kz2(b14));
        P = new cz2(-373493180, false, new vz2((byte) 18));
        Q = new cz2(403318949, false, new vz2(b18));
        R = new cz2(-2116957988, false, new vz2(b19));
        S = new cz2(1595099162, false, new vz2(b9));
        T = new cz2(-1523499755, false, new vz2(b2));
        U = new cz2(2146932798, false, new vz2(b11));
        V = new cz2(-1847736673, false, new uz2(b15));
        W = new cz2(615079449, false, new zz2(b17));
        X = new cz2(396494536, false, new kz2((byte) 12));
        Y = new cz2(1152489960, false, new uz2((byte) 27));
        Z = new float[]{0.2f, 0.65f, 1.1f, 1.55f, 2.0f, 2.45f, 2.85f, 3.2f};
        a0 = new float[]{0.24f, 0.74f, 0.48f, 0.84f, 0.3f, 0.62f, 0.16f, 0.56f};
        b0 = new float[]{0.12f, 0.1f, 0.14f, 0.11f, 0.13f, 0.1f, 0.14f, 0.11f};
        c0 = new double[][]{new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
        d0 = new double[][]{new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
        e0 = new double[]{0.2126d, 0.7152d, 0.0722d};
        f0 = new double[]{0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};
        g0 = new vm4((byte) 4);
        h0 = new StackTraceElement[0];
        i0 = new Object();
    }

    public static boolean a(double d2, double d3, double d4) {
        return ((d3 - d2) + 25.132741228718345d) % 6.283185307179586d < ((d4 - d2) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static double b(double d2) {
        int i2;
        double dPow = Math.pow(Math.abs(d2), 0.42d);
        if (d2 < 0.0d) {
            i2 = -1;
        } else {
            i2 = d2 == 0.0d ? 0 : 1;
        }
        return ((((double) i2) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    public static final float c(n1d n1dVar) {
        long j2 = ((n1dVar.q * 1103515245) + 12345) & 2147483647L;
        n1dVar.q = j2;
        return ((j2 >> 8) % 10000) / 10000.0f;
    }

    public static final float d(p95 p95Var, d95 d95Var, float f2, float f3) {
        return (((0.025f * f3 * f3) + (((1.0f - ((float) Math.exp((-2.4f) * f3))) / 0.9367082f) * ((float) Math.sin(d95Var.a)) * d95Var.b)) * f2) + p95Var.c;
    }

    public static final qi e(long j2) {
        n1d n1dVar = new n1d();
        n1dVar.q = j2 & 2147483647L;
        return new qi((Object) n1dVar, (byte) 28);
    }

    public static final e95 f(float f2) {
        float fB = ee6.b(f2, 0.6f, 3.0f, 0.0f, 1.0f);
        float fP = (p(fB) * 0.25f) + (0.75f * fB);
        return new e95((1.9f * fP) - 0.45f, (((float) Math.sin(fP * 2.0f * 6.2831855f)) * 0.008f) + (0.075f - (0.02f * fP)), (fB * 5.0f) - 3.0f);
    }

    public static double g(double[] dArr) {
        double d2 = dArr[0];
        double[][] dArr2 = c0;
        double[] dArr3 = dArr2[0];
        double d3 = dArr3[0] * d2;
        double d4 = dArr[1];
        double d5 = (dArr3[1] * d4) + d3;
        double d6 = dArr[2];
        double d7 = (dArr3[2] * d6) + d5;
        double[] dArr4 = dArr2[1];
        double d8 = (dArr4[2] * d6) + (dArr4[1] * d4) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        double d9 = (d6 * dArr5[2]) + (d4 * dArr5[1]) + (d2 * dArr5[0]);
        double dB = b(d7);
        double dB2 = b(d8);
        double dB3 = b(d9);
        return Math.atan2(((dB + dB2) - (dB3 * 2.0d)) / 9.0d, ((((-12.0d) * dB2) + (dB * 11.0d)) + dB3) / 11.0d);
    }

    public static double h(double d2) {
        int i2;
        double dAbs = Math.abs(d2);
        double dMax = Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs));
        if (d2 < 0.0d) {
            i2 = -1;
        } else {
            i2 = d2 == 0.0d ? 0 : 1;
        }
        return Math.pow(dMax, 2.380952380952381d) * ((double) i2);
    }

    public static boolean i(double d2) {
        return 0.0d <= d2 && d2 <= 100.0d;
    }

    public static final sr9 j(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new rd7(gt5Var, null));
    }

    public static final sr9 k(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new rd7(null, gt5Var));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void l(Context context, String str) {
        synchronized (a) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Exception e2) {
                        Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e2);
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused3) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x004c A[EXC_TOP_SPLITTER, PHI: r1
      0x004c: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:22:0x004a, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String m(Context context) {
        String attributeValue;
        synchronized (a) {
            attributeValue = "";
            try {
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    try {
                        try {
                            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                            xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                            int depth = xmlPullParserNewPullParser.getDepth();
                            while (true) {
                                int next = xmlPullParserNewPullParser.next();
                                if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                    if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                        attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                try {
                                    fileInputStreamOpenFileInput.close();
                                } catch (IOException unused) {
                                }
                            }
                        } catch (IOException | XmlPullParserException unused2) {
                            Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                            }
                        }
                        if (attributeValue.isEmpty()) {
                            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        }
                    } catch (Throwable th) {
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused4) {
                    return "";
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return attributeValue;
    }

    public static final kb9 n(et5 et5Var, uu5 uu5Var) {
        et5Var.getClass();
        boolean zF = g06.f(uu5Var);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = jn4.B(uu5Var);
            uu5Var.t0(objT);
        }
        hc3 hc3Var = (hc3) objT;
        e4a e4aVarN = tl8.N(et5Var, uu5Var);
        boolean zH = uu5Var.h(zF);
        Object objT2 = uu5Var.T();
        if (zH || objT2 == jy1Var) {
            objT2 = new kb9(hc3Var, zF, new ss5(e4aVarN, (byte) 26));
            uu5Var.t0(objT2);
        }
        return (kb9) objT2;
    }

    public static final float o(float f2, float f3, boolean z2) {
        return ul8.R((f2 + (z2 ? 0.0f : zsk.t(f3, -900.0f, 900.0f) * 0.28f)) / 180.0f) * 180.0f;
    }

    public static final float p(float f2) {
        float fT = zsk.t(f2, 0.0f, 1.0f);
        return cg5.a(fT, 2.0f, 3.0f, fT * fT);
    }

    public static double q(double d2) {
        double d3 = d2 / 100.0d;
        return (d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }
}
