package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u54 {
    public final SharedPreferences a;
    public final String b;
    public final bg2 c;
    public final cvg d;
    public final cvg e;
    public final cvg f;
    public final String g;
    public final cvg h;
    public final cvg i;
    public Map j;
    public final cvg k;
    public final cvg l;
    public final cvg m;
    public final cvg n;
    public final cvg o;
    public final cvg p;
    public final cvg q;
    public final cvg r;
    public final cvg s;

    public u54(SharedPreferences sharedPreferences, String str) {
        bg2 bg2Var = new bg2((byte) 5);
        sharedPreferences.getClass();
        str.getClass();
        this.a = sharedPreferences;
        this.b = str;
        this.c = bg2Var;
        this.d = new cvg(new s54(this, (byte) 0));
        this.e = new cvg(new s54(this, (byte) 11));
        this.f = new cvg(new s54(this, (byte) 12));
        this.g = "com.revenuecat.purchases..attribution";
        this.h = new cvg(new s54(this, (byte) 13));
        this.i = new cvg(new s54(this, (byte) 1));
        this.k = new cvg(new np2((byte) 14));
        this.l = new cvg(new np2((byte) 15));
        this.m = new cvg(new s54(this, (byte) 2));
        this.n = new cvg(new s54(this, (byte) 3));
        this.o = new cvg(new s54(this, (byte) 4));
        new cvg(new s54(this, (byte) 5));
        new cvg(new s54(this, (byte) 6));
        this.p = new cvg(new s54(this, (byte) 7));
        this.q = new cvg(new s54(this, (byte) 8));
        this.r = new cvg(new s54(this, (byte) 9));
        this.s = new cvg(new s54(this, (byte) 10));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x020f A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0215 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0222 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x022c A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0249 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0256 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0260 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x027d A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0287 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x02a4 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x02ae A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x02cb A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x02d5 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x02f2 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x02fc A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0319 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0326 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0330 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x034d A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0357 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0373 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x037d A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0399 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x03a5 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x03af A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x03d2 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x03e4 A[Catch: all -> 0x03fb, TryCatch #0 {, blocks: (B:4:0x0035, B:5:0x0058, B:6:0x005b, B:7:0x0060, B:8:0x0061, B:43:0x01f9, B:44:0x020c, B:45:0x020f, B:46:0x0214, B:47:0x0215, B:81:0x03ca, B:83:0x03d2, B:86:0x03e4, B:88:0x03ec, B:48:0x0222, B:50:0x022c, B:51:0x0249, B:52:0x0256, B:54:0x0260, B:55:0x027d, B:57:0x0287, B:58:0x02a4, B:60:0x02ae, B:61:0x02cb, B:63:0x02d5, B:64:0x02f2, B:66:0x02fc, B:67:0x0319, B:68:0x0326, B:70:0x0330, B:71:0x034d, B:73:0x0357, B:74:0x0373, B:76:0x037d, B:77:0x0399, B:78:0x03a5, B:80:0x03af, B:9:0x006e, B:11:0x0078, B:12:0x0093, B:13:0x00a0, B:15:0x00aa, B:16:0x00c5, B:18:0x00cf, B:19:0x00ea, B:21:0x00f4, B:42:0x01f6, B:22:0x010c, B:24:0x0116, B:25:0x012e, B:27:0x0138, B:28:0x0153, B:29:0x0160, B:31:0x016a, B:32:0x0182, B:34:0x018c, B:35:0x01a6, B:37:0x01b0, B:38:0x01ca, B:39:0x01d6, B:41:0x01e0), top: B:95:0x0035 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x022c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0260, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0287, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x02ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x02d5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x02fc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0330, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0357, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x037d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x03af, please report this as an issue */
    public final synchronized void a(String str, Boolean bool) {
        String str2;
        String str3;
        LinkedHashMap linkedHashMapD0;
        wn wnVar;
        se8 se8Var;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        voh vohVar;
        str.getClass();
        String strB0 = ual.b0(str);
        qe8 qe8Var = qe8.DEBUG;
        byte b = 1;
        dm3 dm3Var = new dm3(qe8Var, str, strB0, b);
        int[] iArr = ye8.a;
        switch (iArr[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    str2 = "[Purchases] - " + se8Var11.name();
                    str3 = (String) dm3Var.b();
                    Log.d(str2, str3);
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null && !e77.i(vohVar.a, bool)) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 3:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w("[Purchases] - " + se8Var12.name(), (String) dm3Var.b());
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 4:
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i("[Purchases] - " + se8Var13.name(), (String) dm3Var.b());
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 5:
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    str2 = "[Purchases] - " + se8Var14.name();
                    str3 = (String) dm3Var.b();
                    Log.d(str2, str3);
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 7:
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i("[Purchases] - " + se8Var15.name(), (String) dm3Var.b());
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 8:
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    str2 = "[Purchases] - " + se8Var16.name();
                    str3 = (String) dm3Var.b();
                    Log.d(str2, str3);
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 9:
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    str2 = "[Purchases] - " + se8Var17.name();
                    str3 = (String) dm3Var.b();
                    Log.d(str2, str3);
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 10:
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w("[Purchases] - " + se8Var18.name(), (String) dm3Var.b());
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 11:
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w("[Purchases] - " + se8Var19.name(), (String) dm3Var.b());
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    Log.w("[Purchases] - " + se8Var20.name(), (String) dm3Var.b());
                }
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                linkedHashMapD0 = jk8.d0(r());
                wnVar = new wn(qe8Var, linkedHashMapD0, b);
                switch (iArr[qe8Var.ordinal()]) {
                    case 1:
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d("[Purchases] - " + se8Var.name(), (String) wnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 3:
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                        }
                        break;
                    case 4:
                        se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                        }
                        break;
                    case 5:
                        se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d("[Purchases] - " + se8Var4.name(), (String) wnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case 7:
                        se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                        }
                        break;
                    case 8:
                        se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d("[Purchases] - " + se8Var6.name(), (String) wnVar.b());
                        }
                        break;
                    case 9:
                        se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d("[Purchases] - " + se8Var7.name(), (String) wnVar.b());
                        }
                        break;
                    case 10:
                        se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                        }
                        break;
                    case 11:
                        se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        break;
                    default:
                        throw new wv2();
                }
                vohVar = (voh) linkedHashMapD0.get(strB0);
                if (vohVar == null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                } else if (bool != null) {
                    linkedHashMapD0.put(strB0, new voh(bool));
                    v(linkedHashMapD0);
                }
                break;
            default:
                throw new wv2();
        }
    }

    public final synchronized SharedPreferences.Editor b(String str, SharedPreferences.Editor editor) {
        SharedPreferences.Editor editorPutString;
        str.getClass();
        editorPutString = editor.putString((String) this.f.getValue(), str);
        editorPutString.getClass();
        return editorPutString;
    }

    public final synchronized void c(pl3 pl3Var, String str) {
        str.getClass();
        pl3Var.getClass();
        JSONObject jSONObject = pl3Var.B;
        jSONObject.put("schema_version", 3);
        jSONObject.put("verification_result", pl3Var.q.t.name());
        jSONObject.put("customer_info_request_date", pl3Var.v.getTime());
        jSONObject.put("customer_info_original_source", pl3Var.C.name());
        this.a.edit().putString(f(str), jSONObject.toString()).apply();
        w(str);
    }

    public final synchronized void d(String str) {
        SharedPreferences.Editor editorEdit;
        editorEdit = this.a.edit();
        editorEdit.getClass();
        synchronized (this) {
            try {
                editorEdit.remove(g(str));
                editorEdit.remove(f(str));
            } catch (Throwable th) {
                throw th;
            }
        }
        editorEdit.apply();
    }

    public final synchronized void e() {
        String str = (String) this.s.getValue();
        str.getClass();
        this.a.edit().remove(str).apply();
    }

    public final String f(String str) {
        str.getClass();
        return ((String) this.e.getValue()) + '.' + str;
    }

    public final String g(String str) {
        str.getClass();
        return ((String) this.o.getValue()) + '.' + str;
    }

    public final Set h(String str) {
        try {
            Map<String, ?> all = this.a.getAll();
            if (all != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    key.getClass();
                    if (edg.E0(key, str, false)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                if (setKeySet != null) {
                    return setKeySet;
                }
            }
        } catch (NullPointerException unused) {
        }
        return tp4.q;
    }

    public final synchronized List i(Map map) {
        return ql2.y1(jk8.U(map, p()).values());
    }

    public final String j() {
        return (String) this.d.getValue();
    }

    public final synchronized String k() {
        return this.a.getString((String) this.f.getValue(), null);
    }

    public final pl3 l(String str) {
        str.getClass();
        String string = this.a.getString(f(str), null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                int iOptInt = jSONObject.optInt("schema_version");
                String string2 = jSONObject.has("verification_result") ? jSONObject.getString("verification_result") : "NOT_REQUESTED";
                long jOptLong = jSONObject.optLong("customer_info_request_date");
                Long lValueOf = Long.valueOf(jOptLong);
                if (jOptLong <= 0) {
                    lValueOf = null;
                }
                Date date = lValueOf != null ? new Date(lValueOf.longValue()) : null;
                String strJ0 = v7h.j0("customer_info_original_source", jSONObject);
                cm3.Companion.getClass();
                cm3 cm3VarA = bm3.a(strJ0);
                jSONObject.remove("verification_result");
                jSONObject.remove("customer_info_request_date");
                jSONObject.remove("customer_info_original_source");
                string2.getClass();
                yxi yxiVarValueOf = yxi.valueOf(string2);
                if (iOptInt == 3) {
                    return pp6.f(jSONObject, date, yxiVarValueOf, cm3VarA, true, tp4.q);
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public final JSONObject m(String str) {
        str.getClass();
        String string = this.a.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            return null;
        }
    }

    public final synchronized String n() {
        return this.a.getString((String) this.e.getValue(), null);
    }

    public final synchronized Long o() {
        return this.a.contains((String) this.s.getValue()) ? Long.valueOf(this.a.getLong((String) this.s.getValue(), 0L)) : null;
    }

    public final synchronized Set p() {
        Set setKeySet;
        String str;
        String str2;
        setKeySet = r().keySet();
        qe8 qe8Var = qe8.DEBUG;
        t54 t54Var = new t54(qe8Var, setKeySet, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    str = "[Purchases] - " + se8Var.name();
                    str2 = (String) t54Var.b();
                    Log.d(str, str2);
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w("[Purchases] - " + se8Var2.name(), (String) t54Var.b());
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i("[Purchases] - " + se8Var3.name(), (String) t54Var.b());
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    str = "[Purchases] - " + se8Var4.name();
                    str2 = (String) t54Var.b();
                    Log.d(str, str2);
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i("[Purchases] - " + se8Var5.name(), (String) t54Var.b());
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    str = "[Purchases] - " + se8Var6.name();
                    str2 = (String) t54Var.b();
                    Log.d(str, str2);
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    str = "[Purchases] - " + se8Var7.name();
                    str2 = (String) t54Var.b();
                    Log.d(str, str2);
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w("[Purchases] - " + se8Var8.name(), (String) t54Var.b());
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w("[Purchases] - " + se8Var9.name(), (String) t54Var.b());
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w("[Purchases] - " + se8Var10.name(), (String) t54Var.b());
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) t54Var.b());
                break;
            default:
                throw new wv2();
        }
        return setKeySet;
    }

    public final synchronized String q() {
        String string;
        string = this.a.getString((String) this.k.getValue(), null);
        if (string == null) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d("[Purchases] - " + se8Var.name(), "Getting storefront from cache was null.");
            }
        }
        return string;
    }

    public final synchronized Map r() {
        Map map = this.j;
        if (map != null) {
            return map;
        }
        Map mapT = t();
        this.j = mapT;
        return mapT;
    }

    public final synchronized boolean s(String str, boolean z) {
        Date date;
        str.getClass();
        synchronized (this) {
            try {
                date = new Date(this.a.getLong(g(str), 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
        return iq3.a(date, z, bg2Var, hq3.z);
        bg2 bg2Var = this.c;
        int i = iq3.c;
        return iq3.a(date, z, bg2Var, hq3.z);
    }

    public final Map t() {
        String str;
        String str2;
        cvg cvgVar = this.h;
        String str3 = (String) this.i.getValue();
        SharedPreferences sharedPreferences = this.a;
        String string = sharedPreferences.getString(str3, null);
        try {
            if (string != null) {
                return (Map) ha7.d.b(v54.b, string);
            }
            Set<String> stringSet = sharedPreferences.getStringSet((String) cvgVar.getValue(), null);
            Set setD1 = stringSet != null ? ql2.D1(stringSet) : null;
            if (setD1 != null) {
                Set set = setD1;
                int iQ = kk8.Q(rl2.t0(set, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj : set) {
                    linkedHashMap.put(obj, new voh(null));
                }
                v(linkedHashMap);
                sharedPreferences.edit().remove((String) cvgVar.getValue()).apply();
                qe8 qe8Var = qe8.DEBUG;
                wn wnVar = new wn(qe8Var, linkedHashMap, (byte) 2);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            str = "[Purchases] - " + se8Var.name();
                            str2 = (String) wnVar.b();
                            Log.d(str, str2);
                        }
                        return linkedHashMap;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        return linkedHashMap;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                            return linkedHashMap;
                        }
                        return linkedHashMap;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                            return linkedHashMap;
                        }
                        return linkedHashMap;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            str = "[Purchases] - " + se8Var4.name();
                            str2 = (String) wnVar.b();
                            Log.d(str, str2);
                        }
                        return linkedHashMap;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        return linkedHashMap;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                            return linkedHashMap;
                        }
                        return linkedHashMap;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            str = "[Purchases] - " + se8Var6.name();
                            str2 = (String) wnVar.b();
                            Log.d(str, str2);
                        }
                        return linkedHashMap;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            str = "[Purchases] - " + se8Var7.name();
                            str2 = (String) wnVar.b();
                            Log.d(str, str2);
                        }
                        return linkedHashMap;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                            return linkedHashMap;
                        }
                        return linkedHashMap;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                            return linkedHashMap;
                        }
                        return linkedHashMap;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        return linkedHashMap;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                            return linkedHashMap;
                        }
                        return linkedHashMap;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) wnVar.b());
                        return linkedHashMap;
                    default:
                        throw new wv2();
                }
            }
            return np4.q;
        } catch (ClassCastException | o9e | IllegalArgumentException unused) {
        }
    }

    public final void u(String str, String str2) {
        str.getClass();
        this.a.edit().putString(str, str2).apply();
    }

    public final synchronized void v(LinkedHashMap linkedHashMap) {
        String str;
        String str2;
        qe8 qe8Var = qe8.DEBUG;
        wn wnVar = new wn(qe8Var, linkedHashMap, (byte) 3);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    str = "[Purchases] - " + se8Var.name();
                    str2 = (String) wnVar.b();
                    Log.d(str, str2);
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w("[Purchases] - " + se8Var2.name(), (String) wnVar.b());
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i("[Purchases] - " + se8Var3.name(), (String) wnVar.b());
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    str = "[Purchases] - " + se8Var4.name();
                    str2 = (String) wnVar.b();
                    Log.d(str, str2);
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i("[Purchases] - " + se8Var5.name(), (String) wnVar.b());
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    str = "[Purchases] - " + se8Var6.name();
                    str2 = (String) wnVar.b();
                    Log.d(str, str2);
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    str = "[Purchases] - " + se8Var7.name();
                    str2 = (String) wnVar.b();
                    Log.d(str, str2);
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w("[Purchases] - " + se8Var8.name(), (String) wnVar.b());
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w("[Purchases] - " + se8Var9.name(), (String) wnVar.b());
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w("[Purchases] - " + se8Var10.name(), (String) wnVar.b());
                }
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) wnVar.b());
                u((String) this.i.getValue(), ha7.d.c(v54.b, linkedHashMap));
                this.j = linkedHashMap;
                break;
            default:
                throw new wv2();
        }
    }

    public final synchronized void w(String str) {
        str.getClass();
        Date date = new Date();
        synchronized (this) {
            try {
                this.a.edit().putLong(g(str), date.getTime()).apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final SharedPreferences.Editor x() {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.getClass();
        return editorEdit;
    }

    public final synchronized String y() {
        String string = this.a.getString((String) this.q.getValue(), null);
        if (string == null) {
            return null;
        }
        this.a.edit().remove((String) this.q.getValue()).remove((String) this.s.getValue()).apply();
        return string;
    }
}
