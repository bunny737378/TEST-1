package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class uj5 implements sj5 {
    public final gt a;
    public final gt b;
    public final qj5 e;
    public g3a g;
    public lk5 i;
    public final h4a c = new h4a(0, new t57[16]);
    public final lk5 d = new lk5(2, 14, null);
    public final tj5 f = new tj5(this);
    public final p3a h = new p3a(1);

    public uj5(gt gtVar, gt gtVar2) {
        this.a = gtVar;
        this.b = gtVar2;
        this.e = new qj5(this, gtVar2);
    }

    public final boolean b(boolean z) {
        aca acaVar;
        if (g() != null) {
            lk5 lk5VarG = g();
            j(null);
            if (lk5VarG != null) {
                gk5 gk5Var = gk5.q;
                gk5 gk5Var2 = gk5.u;
                lk5VarG.u1(gk5Var, gk5Var2);
                if (!lk5VarG.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var = lk5VarG.q.w;
                ci7 ci7VarS = rn3.S(lk5VarG);
                while (ci7VarS != null) {
                    if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                        while (rr9Var != null) {
                            if ((rr9Var.u & 1024) != 0) {
                                rr9 rr9VarK = rr9Var;
                                h4a h4aVar = null;
                                while (rr9VarK != null) {
                                    if (rr9VarK instanceof lk5) {
                                        ((lk5) rr9VarK).u1(gk5.t, gk5Var2);
                                    } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                        int i = 0;
                                        for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                            if ((rr9Var2.u & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    rr9VarK = rr9Var2;
                                                } else {
                                                    if (h4aVar == null) {
                                                        h4aVar = new h4a(0, new rr9[16]);
                                                    }
                                                    if (rr9VarK != null) {
                                                        h4aVar.b(rr9VarK);
                                                        rr9VarK = null;
                                                    }
                                                    h4aVar.b(rr9Var2);
                                                }
                                            }
                                        }
                                        if (i != 1) {
                                        }
                                    }
                                    rr9VarK = rn3.K(h4aVar);
                                }
                            }
                            rr9Var = rr9Var.w;
                        }
                    }
                    ci7VarS = ci7VarS.v();
                    rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
                }
            }
        }
        return true;
    }

    public final boolean c(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = dq4.x(this.d, i).ordinal()) == 0) {
            b(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                qp3.c();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            d();
        }
        return z3;
    }

    public final void d() {
        gt gtVar = this.a;
        if (gtVar.isFocused() || gtVar.hasFocus()) {
            gtVar.clearFocus();
        } else if (gtVar.hasFocus()) {
            View viewFindFocus = gtVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            gtVar.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013d A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x017a A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x018a A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x018f  */
    /* JADX WARN: Code duplicated, block: B:309:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x00fe A[EDGE_INSN: B:310:0x00fe->B:81:0x00fe BREAK  A[LOOP:11: B:44:0x0091->B:312:0x0091, LOOP_LABEL: LOOP:11: B:44:0x0091->B:312:0x0091], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0186 A[EDGE_INSN: B:329:0x0186->B:125:0x0186 BREAK  A[LOOP:15: B:88:0x0119->B:333:0x0119, LOOP_LABEL: LOOP:15: B:88:0x0119->B:333:0x0119], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0183 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x016c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009f A[ADDED_TO_REGION, LOOP:12: B:47:0x009f->B:73:0x00e9, LOOP_START, PHI: r5
      0x009f: PHI (r5v31 rr9) = (r5v25 rr9), (r5v32 rr9) binds: [B:46:0x009d, B:73:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0102 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0108 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x010e A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x011b A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0127 A[ADDED_TO_REGION, LOOP:16: B:91:0x0127->B:117:0x0171, LOOP_START, PHI: r12
      0x0127: PHI (r12v14 rr9) = (r12v8 rr9), (r12v15 rr9) binds: [B:90:0x0125, B:117:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0129 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x012f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0133 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0137 A[Catch: all -> 0x0300, TryCatch #0 {all -> 0x0300, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0027, B:10:0x002b, B:11:0x0033, B:21:0x004e, B:24:0x0059, B:26:0x005f, B:27:0x0064, B:30:0x006d, B:32:0x0071, B:34:0x0077, B:130:0x0192, B:132:0x0198, B:133:0x019b, B:135:0x01a6, B:138:0x01b4, B:142:0x01be, B:145:0x01c4, B:146:0x01c9, B:149:0x01d1, B:151:0x01d7, B:153:0x01db, B:155:0x01e3, B:157:0x01e9, B:161:0x01f1, B:163:0x01fa, B:164:0x01fe, B:165:0x0201, B:167:0x0206, B:168:0x020b, B:169:0x020e, B:171:0x0214, B:173:0x0218, B:176:0x0221, B:178:0x0229, B:182:0x023b, B:184:0x0240, B:186:0x0244, B:207:0x0283, B:189:0x024e, B:191:0x0254, B:193:0x0258, B:195:0x0260, B:197:0x0266, B:201:0x026e, B:203:0x0277, B:204:0x027b, B:205:0x027e, B:208:0x0288, B:210:0x0294, B:212:0x0299, B:214:0x029d, B:235:0x02db, B:217:0x02a6, B:219:0x02ac, B:221:0x02b0, B:223:0x02b8, B:225:0x02be, B:229:0x02c6, B:231:0x02cf, B:232:0x02d3, B:233:0x02d6, B:237:0x02e2, B:239:0x02e9, B:40:0x0082, B:42:0x0088, B:43:0x008b, B:45:0x0093, B:48:0x00a1, B:52:0x00ab, B:54:0x00af, B:56:0x00b5, B:58:0x00b9, B:60:0x00c1, B:62:0x00c7, B:66:0x00cf, B:68:0x00d8, B:69:0x00dc, B:70:0x00df, B:72:0x00e4, B:81:0x00fe, B:83:0x0102, B:73:0x00e9, B:74:0x00ec, B:76:0x00f2, B:78:0x00f6, B:84:0x0108, B:86:0x010e, B:87:0x0111, B:89:0x011b, B:92:0x0129, B:96:0x0133, B:98:0x0137, B:100:0x013d, B:102:0x0141, B:104:0x0149, B:106:0x014f, B:110:0x0157, B:112:0x0160, B:113:0x0164, B:114:0x0167, B:116:0x016c, B:125:0x0186, B:127:0x018a, B:117:0x0171, B:118:0x0174, B:120:0x017a, B:122:0x017e, B:12:0x0037, B:14:0x003d, B:16:0x0041, B:18:0x0047, B:20:0x004b), top: B:249:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [h4a] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [h4a] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v25, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v29, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v30, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [h4a] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [h4a] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [rr9] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [rr9] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v5, types: [h4a] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final boolean e(KeyEvent keyEvent, et5 et5Var) {
        rr9 rr9Var;
        ci7 ci7VarS;
        ?? K;
        pz3 pz3Var;
        rr9 rr9Var2;
        aca acaVar;
        ?? h4aVar;
        rr9 rr9Var3;
        ci7 ci7VarS2;
        ?? K2;
        pz3 pz3Var2;
        aca acaVar2;
        ?? h4aVar2;
        int size;
        aca acaVar3;
        boolean z;
        lk5 lk5Var = this.d;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.e.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            } else {
                long jW = gq4.W(keyEvent);
                int iX = gq4.X(keyEvent);
                if (dq4.l(iX, 2)) {
                    g3a g3aVar = this.g;
                    if (g3aVar == null) {
                        g3aVar = new g3a(3);
                        this.g = g3aVar;
                    }
                    g3aVar.d(jW);
                } else if (dq4.l(iX, 1)) {
                    g3a g3aVar2 = this.g;
                    if (g3aVar2 != null && g3aVar2.a(jW)) {
                        g3a g3aVar3 = this.g;
                        if (g3aVar3 != null) {
                            g3aVar3.e(jW);
                        }
                    }
                }
                lk5 lk5VarM = gq4.M(lk5Var);
                if (lk5VarM != null) {
                    if (!lk5VarM.q.F) {
                        j17.c("visitLocalDescendants called on an unattached node");
                    }
                    rr9 rr9Var4 = lk5VarM.q;
                    if ((rr9Var4.v & 9216) != 0) {
                        rr9Var2 = null;
                        while (true) {
                            rr9Var4 = rr9Var4.x;
                            if (rr9Var4 == null) {
                                break;
                            }
                            int i = rr9Var4.u;
                            if ((i & 9216) != 0) {
                                if ((i & 1024) != 0) {
                                    break;
                                }
                                rr9Var2 = rr9Var4;
                            }
                        }
                    } else {
                        rr9Var2 = null;
                    }
                    if (rr9Var2 == null) {
                        if (lk5VarM == null) {
                            if (!lk5Var.q.F) {
                                j17.c("visitAncestors called on an unattached node");
                            }
                            rr9Var = lk5Var.q.w;
                            ci7VarS = rn3.S(lk5Var);
                            loop15: while (true) {
                                if (ci7VarS != null) {
                                    K = 0;
                                    break;
                                }
                                if ((((rr9) ci7VarS.Y.g).v & 8192) != 0) {
                                    while (rr9Var != null) {
                                        if ((rr9Var.u & 8192) != 0) {
                                            K = rr9Var;
                                            h4aVar = 0;
                                            while (K != 0) {
                                                if (!(K instanceof sd7)) {
                                                    break loop15;
                                                    break loop15;
                                                }
                                                if ((K.u & 8192) == 0) {
                                                }
                                                K = rn3.K(h4aVar);
                                            }
                                        }
                                        rr9Var = rr9Var.w;
                                    }
                                }
                                ci7VarS = ci7VarS.v();
                                if (ci7VarS != null) {
                                }
                            }
                            pz3Var = (sd7) K;
                            if (pz3Var != null) {
                                rr9Var2 = ((rr9) pz3Var).q;
                            } else {
                                rr9Var2 = null;
                            }
                        } else {
                            if (!lk5VarM.q.F) {
                                j17.c("visitAncestors called on an unattached node");
                            }
                            rr9Var3 = lk5VarM.q;
                            ci7VarS2 = rn3.S(lk5VarM);
                            loop11: while (true) {
                                if (ci7VarS2 != null) {
                                    K2 = 0;
                                    break;
                                }
                                if ((((rr9) ci7VarS2.Y.g).v & 8192) != 0) {
                                    while (rr9Var3 != null) {
                                        if ((rr9Var3.u & 8192) != 0) {
                                            h4aVar2 = 0;
                                            K2 = rr9Var3;
                                            while (K2 != 0) {
                                                if (!(K2 instanceof sd7)) {
                                                    break loop11;
                                                    break loop11;
                                                }
                                                if ((K2.u & 8192) == 0) {
                                                }
                                                K2 = rn3.K(h4aVar2);
                                            }
                                        }
                                        rr9Var3 = rr9Var3.w;
                                    }
                                }
                                ci7VarS2 = ci7VarS2.v();
                                if (ci7VarS2 != null) {
                                }
                            }
                            pz3Var2 = (sd7) K2;
                            if (pz3Var2 != null) {
                                rr9Var2 = ((rr9) pz3Var2).q;
                            } else {
                                if (!lk5Var.q.F) {
                                    j17.c("visitAncestors called on an unattached node");
                                }
                                rr9Var = lk5Var.q.w;
                                ci7VarS = rn3.S(lk5Var);
                                loop15: while (true) {
                                    if (ci7VarS != null) {
                                        K = 0;
                                        break;
                                    }
                                    if ((((rr9) ci7VarS.Y.g).v & 8192) != 0) {
                                        while (rr9Var != null) {
                                            if ((rr9Var.u & 8192) != 0) {
                                                K = rr9Var;
                                                h4aVar = 0;
                                                while (K != 0) {
                                                    if (!(K instanceof sd7)) {
                                                        break loop15;
                                                        break loop15;
                                                    }
                                                    if ((K.u & 8192) == 0) {
                                                    }
                                                    K = rn3.K(h4aVar);
                                                }
                                            }
                                            rr9Var = rr9Var.w;
                                        }
                                    }
                                    ci7VarS = ci7VarS.v();
                                    if (ci7VarS != null) {
                                    }
                                }
                                pz3Var = (sd7) K;
                                if (pz3Var != null) {
                                    rr9Var2 = ((rr9) pz3Var).q;
                                } else {
                                    rr9Var2 = null;
                                }
                            }
                        }
                    }
                } else if (lk5VarM == null) {
                    if (!lk5Var.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9Var = lk5Var.q.w;
                    ci7VarS = rn3.S(lk5Var);
                    loop15: while (true) {
                        if (ci7VarS != null) {
                            K = 0;
                            break;
                        }
                        if ((((rr9) ci7VarS.Y.g).v & 8192) != 0) {
                            while (rr9Var != null) {
                                if ((rr9Var.u & 8192) != 0) {
                                    K = rr9Var;
                                    h4aVar = 0;
                                    while (K != 0) {
                                        if (!(K instanceof sd7)) {
                                            break loop15;
                                        }
                                        if ((K.u & 8192) == 0 && (K instanceof sz3)) {
                                            rr9 rr9Var5 = ((sz3) K).H;
                                            int i2 = 0;
                                            K = K;
                                            h4aVar = h4aVar;
                                            while (rr9Var5 != null) {
                                                if ((rr9Var5.u & 8192) != 0) {
                                                    i2++;
                                                    h4aVar = h4aVar;
                                                    if (i2 == 1) {
                                                        K = rr9Var5;
                                                    } else {
                                                        if (h4aVar == 0) {
                                                            h4aVar = new h4a(0, new rr9[16]);
                                                        }
                                                        if (K != 0) {
                                                            h4aVar.b(K);
                                                            K = 0;
                                                        }
                                                        h4aVar.b(rr9Var5);
                                                    }
                                                }
                                                rr9Var5 = rr9Var5.x;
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
                        rr9Var = (ci7VarS != null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
                    }
                    pz3Var = (sd7) K;
                    if (pz3Var != null) {
                        rr9Var2 = ((rr9) pz3Var).q;
                    } else {
                        rr9Var2 = null;
                    }
                } else {
                    if (!lk5VarM.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9Var3 = lk5VarM.q;
                    ci7VarS2 = rn3.S(lk5VarM);
                    loop11: while (true) {
                        if (ci7VarS2 != null) {
                            K2 = 0;
                            break;
                        }
                        if ((((rr9) ci7VarS2.Y.g).v & 8192) != 0) {
                            while (rr9Var3 != null) {
                                if ((rr9Var3.u & 8192) != 0) {
                                    h4aVar2 = 0;
                                    K2 = rr9Var3;
                                    while (K2 != 0) {
                                        if (!(K2 instanceof sd7)) {
                                            break loop11;
                                        }
                                        if ((K2.u & 8192) == 0 && (K2 instanceof sz3)) {
                                            rr9 rr9Var6 = ((sz3) K2).H;
                                            int i3 = 0;
                                            K2 = K2;
                                            h4aVar2 = h4aVar2;
                                            while (rr9Var6 != null) {
                                                if ((rr9Var6.u & 8192) != 0) {
                                                    i3++;
                                                    h4aVar2 = h4aVar2;
                                                    if (i3 == 1) {
                                                        K2 = rr9Var6;
                                                    } else {
                                                        if (h4aVar2 == 0) {
                                                            h4aVar2 = new h4a(0, new rr9[16]);
                                                        }
                                                        if (K2 != 0) {
                                                            h4aVar2.b(K2);
                                                            K2 = 0;
                                                        }
                                                        h4aVar2.b(rr9Var6);
                                                    }
                                                }
                                                rr9Var6 = rr9Var6.x;
                                                K2 = K2;
                                                h4aVar2 = h4aVar2;
                                            }
                                            if (i3 != 1) {
                                            }
                                        }
                                        K2 = rn3.K(h4aVar2);
                                    }
                                }
                                rr9Var3 = rr9Var3.w;
                            }
                        }
                        ci7VarS2 = ci7VarS2.v();
                        rr9Var3 = (ci7VarS2 != null || (acaVar2 = ci7VarS2.Y) == null) ? null : (oxg) acaVar2.f;
                    }
                    pz3Var2 = (sd7) K2;
                    if (pz3Var2 != null) {
                        rr9Var2 = ((rr9) pz3Var2).q;
                    } else {
                        if (!lk5Var.q.F) {
                            j17.c("visitAncestors called on an unattached node");
                        }
                        rr9Var = lk5Var.q.w;
                        ci7VarS = rn3.S(lk5Var);
                        loop15: while (true) {
                            if (ci7VarS != null) {
                                K = 0;
                                break;
                            }
                            if ((((rr9) ci7VarS.Y.g).v & 8192) != 0) {
                                while (rr9Var != null) {
                                    if ((rr9Var.u & 8192) != 0) {
                                        K = rr9Var;
                                        h4aVar = 0;
                                        while (K != 0) {
                                            if (!(K instanceof sd7)) {
                                                break loop15;
                                                break loop15;
                                            }
                                            if ((K.u & 8192) == 0) {
                                            }
                                            K = rn3.K(h4aVar);
                                        }
                                    }
                                    rr9Var = rr9Var.w;
                                }
                            }
                            ci7VarS = ci7VarS.v();
                            if (ci7VarS != null) {
                            }
                        }
                        pz3Var = (sd7) K;
                        if (pz3Var != null) {
                            rr9Var2 = ((rr9) pz3Var).q;
                        } else {
                            rr9Var2 = null;
                        }
                    }
                }
                if (rr9Var2 != null) {
                    if (!rr9Var2.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9 rr9Var7 = rr9Var2.q.w;
                    ci7 ci7VarS3 = rn3.S(rr9Var2);
                    ArrayList arrayList = null;
                    while (ci7VarS3 != null) {
                        if ((((rr9) ci7VarS3.Y.g).v & 8192) != 0) {
                            while (rr9Var7 != null) {
                                if ((rr9Var7.u & 8192) != 0) {
                                    rr9 rr9VarK = rr9Var7;
                                    h4a h4aVar3 = null;
                                    while (rr9VarK != null) {
                                        if (rr9VarK instanceof sd7) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(rr9VarK);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (rr9VarK.u & 8192) != 0 && (rr9VarK instanceof sz3)) {
                                            int i4 = 0;
                                            for (rr9 rr9Var8 = ((sz3) rr9VarK).H; rr9Var8 != null; rr9Var8 = rr9Var8.x) {
                                                if ((rr9Var8.u & 8192) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        rr9VarK = rr9Var8;
                                                    } else {
                                                        if (h4aVar3 == null) {
                                                            h4aVar3 = new h4a(0, new rr9[16]);
                                                        }
                                                        if (rr9VarK != null) {
                                                            h4aVar3.b(rr9VarK);
                                                            rr9VarK = null;
                                                        }
                                                        h4aVar3.b(rr9Var8);
                                                    }
                                                }
                                            }
                                            if (i4 != 1) {
                                            }
                                        }
                                        rr9VarK = rn3.K(h4aVar3);
                                    }
                                }
                                rr9Var7 = rr9Var7.w;
                            }
                        }
                        ci7VarS3 = ci7VarS3.v();
                        rr9Var7 = (ci7VarS3 == null || (acaVar3 = ci7VarS3.Y) == null) ? null : (oxg) acaVar3.f;
                    }
                    if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                        while (true) {
                            int i5 = size - 1;
                            if (!((sd7) arrayList.get(size)).p(keyEvent)) {
                                if (i5 < 0) {
                                    break;
                                }
                                size = i5;
                            }
                            Trace.endSection();
                            return true;
                        }
                    }
                    ?? K3 = rr9Var2.q;
                    ?? h4aVar4 = 0;
                    while (K3 != 0) {
                        if (K3 instanceof sd7) {
                            if (((sd7) K3).p(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                        } else if ((K3.u & 8192) != 0 && (K3 instanceof sz3)) {
                            rr9 rr9Var9 = ((sz3) K3).H;
                            int i6 = 0;
                            h4aVar4 = h4aVar4;
                            K3 = K3;
                            while (rr9Var9 != null) {
                                if ((rr9Var9.u & 8192) != 0) {
                                    i6++;
                                    h4aVar4 = h4aVar4;
                                    if (i6 == 1) {
                                        K3 = rr9Var9;
                                    } else {
                                        if (h4aVar4 == 0) {
                                            h4aVar4 = new h4a(0, new rr9[16]);
                                        }
                                        if (K3 != 0) {
                                            h4aVar4.b(K3);
                                            K3 = 0;
                                        }
                                        h4aVar4.b(rr9Var9);
                                    }
                                }
                                rr9Var9 = rr9Var9.x;
                                h4aVar4 = h4aVar4;
                                K3 = K3;
                            }
                            if (i6 != 1) {
                            }
                        }
                        K3 = rn3.K(h4aVar4);
                    }
                    if (!((Boolean) et5Var.b()).booleanValue()) {
                        ?? K4 = rr9Var2.q;
                        ?? h4aVar5 = 0;
                        while (K4 != 0) {
                            if (K4 instanceof sd7) {
                                if (((sd7) K4).S(keyEvent)) {
                                }
                            } else if ((K4.u & 8192) != 0 && (K4 instanceof sz3)) {
                                rr9 rr9Var10 = ((sz3) K4).H;
                                int i7 = 0;
                                K4 = K4;
                                h4aVar5 = h4aVar5;
                                while (rr9Var10 != null) {
                                    if ((rr9Var10.u & 8192) != 0) {
                                        i7++;
                                        h4aVar5 = h4aVar5;
                                        if (i7 == 1) {
                                            K4 = rr9Var10;
                                        } else {
                                            if (h4aVar5 == 0) {
                                                h4aVar5 = new h4a(0, new rr9[16]);
                                            }
                                            if (K4 != 0) {
                                                h4aVar5.b(K4);
                                                K4 = 0;
                                            }
                                            h4aVar5.b(rr9Var10);
                                        }
                                    }
                                    rr9Var10 = rr9Var10.x;
                                    K4 = K4;
                                    h4aVar5 = h4aVar5;
                                }
                                if (i7 != 1) {
                                }
                            }
                            K4 = rn3.K(h4aVar5);
                        }
                        if (arrayList != null) {
                            int size2 = arrayList.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                if (!((sd7) arrayList.get(i8)).S(keyEvent)) {
                                }
                            }
                        }
                    }
                    Trace.endSection();
                    return true;
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean f(int i, b1d b1dVar, gt5 gt5Var) {
        lk5 lk5Var = this.d;
        lk5 lk5VarM = gq4.M(lk5Var);
        gt gtVar = this.b;
        if (lk5VarM != null) {
            ck5 ck5VarK = gq4.K(lk5VarM, i, gtVar.getLayoutDirection());
            ck5 ck5Var = ck5.b;
            if (!e77.i(ck5VarK, lt4.y())) {
                if (e77.i(ck5VarK, lt4.I())) {
                    lk5 lk5VarM2 = gq4.M(lk5Var);
                    if (lk5VarM2 != null) {
                        return (Boolean) gt5Var.j(lk5VarM2);
                    }
                } else if (!e77.i(ck5VarK, lt4.z())) {
                    if (ck5VarK == lt4.z()) {
                        ds.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        return null;
                    }
                    if (ck5VarK == lt4.y()) {
                        ds.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        return null;
                    }
                    boolean z = false;
                    if (ck5VarK.a().u == 0) {
                        System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                    } else {
                        h4a h4aVarA = ck5VarK.a();
                        Object[] objArr = h4aVarA.q;
                        int i2 = h4aVarA.u;
                        boolean z2 = false;
                        for (int i3 = 0; i3 < i2; i3++) {
                            pz3 pz3Var = (ek5) objArr[i3];
                            if (!((rr9) pz3Var).q.F) {
                                j17.c("visitChildren called on an unattached node");
                            }
                            h4a h4aVar = new h4a(0, new rr9[16]);
                            rr9 rr9Var = ((rr9) pz3Var).q;
                            rr9 rr9Var2 = rr9Var.x;
                            if (rr9Var2 == null) {
                                rn3.p(h4aVar, rr9Var);
                            } else {
                                h4aVar.b(rr9Var2);
                            }
                            while (true) {
                                int i4 = h4aVar.u;
                                if (i4 == 0) {
                                    break;
                                }
                                rr9 rr9VarK = (rr9) h4aVar.m(i4 - 1);
                                if ((rr9VarK.v & 1024) == 0) {
                                    rn3.p(h4aVar, rr9VarK);
                                } else {
                                    while (rr9VarK != null) {
                                        if ((rr9VarK.u & 1024) != 0) {
                                            h4a h4aVar2 = null;
                                            while (rr9VarK != null) {
                                                if (rr9VarK instanceof lk5) {
                                                    if (((Boolean) gt5Var.j((lk5) rr9VarK)).booleanValue()) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                                    int i5 = 0;
                                                    for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                                        if ((rr9Var3.u & 1024) != 0) {
                                                            i5++;
                                                            if (i5 == 1) {
                                                                rr9VarK = rr9Var3;
                                                            } else {
                                                                if (h4aVar2 == null) {
                                                                    h4aVar2 = new h4a(0, new rr9[16]);
                                                                }
                                                                if (rr9VarK != null) {
                                                                    h4aVar2.b(rr9VarK);
                                                                    rr9VarK = null;
                                                                }
                                                                h4aVar2.b(rr9Var3);
                                                            }
                                                        }
                                                    }
                                                    if (i5 != 1) {
                                                    }
                                                }
                                                rr9VarK = rn3.K(h4aVar2);
                                            }
                                            break;
                                        }
                                        rr9VarK = rr9VarK.x;
                                    }
                                }
                            }
                        }
                        z = z2;
                    }
                    return Boolean.valueOf(z);
                }
            }
            return null;
        }
        lk5VarM = null;
        return gq4.O(lk5Var, i, gtVar.getLayoutDirection(), b1dVar, new sm4((byte) 5, gt5Var, (Object) lk5VarM, (Object) this));
    }

    public final lk5 g() {
        lk5 lk5Var = this.i;
        if (lk5Var == null || !lk5Var.F) {
            return null;
        }
        return lk5Var;
    }

    public final boolean h(int i, boolean z) {
        lk5 lk5VarG = g();
        gt gtVar = this.a;
        if (lk5VarG == null || !lk5VarG.G || !gtVar.w(i)) {
            o1d o1dVar = new o1d();
            o1dVar.q = Boolean.FALSE;
            lk5 lk5VarG2 = g();
            Boolean boolF = f(i, gtVar.getEmbeddedViewFocusRect(), new ra((Object) o1dVar, i, (byte) 5));
            if (!e77.i(boolF, Boolean.TRUE) || lk5VarG2 == g()) {
                if (boolF != null && o1dVar.q != null) {
                    if (!boolF.booleanValue() || !((Boolean) o1dVar.q).booleanValue()) {
                        if (as4.O(i) && z && c(i, false, false)) {
                            Boolean boolF2 = f(i, null, new ss(i, (byte) 18));
                            if (boolF2 != null ? boolF2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean i(int i) {
        if (!c(i, false, false)) {
            return false;
        }
        Boolean boolF = f(i, null, new ss(i, (byte) 17));
        boolean zBooleanValue = boolF != null ? boolF.booleanValue() : false;
        if (!zBooleanValue) {
            d();
        }
        return zBooleanValue;
    }

    public final void j(lk5 lk5Var) {
        lk5 lk5Var2 = this.i;
        this.i = lk5Var;
        p3a p3aVar = this.h;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((rj5) objArr[i2]).a(lk5Var2, lk5Var);
        }
    }
}
