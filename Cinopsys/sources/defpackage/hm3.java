package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hm3 {
    public static final float[] a;
    public static final float[] b;
    public static final cvg c;
    public static final String d;

    static {
        float[] fArrA = a(new float[]{-72.0f, 0.04f, 0.17f, 168.0f, 0.02f, 0.13f, 58.0f, 0.1f, 0.21f, -128.0f, 0.35f, 0.8f, -44.0f, 0.41f, 0.62f, 12.0f, 0.33f, 0.95f, 98.0f, 0.37f, 0.78f, 150.0f, 0.42f, 0.66f, 200.0f, 0.31f, 1.0f, -86.0f, 0.4f, 0.55f, 62.0f, 0.5f, 1.5f, 232.0f, 0.52f, 1.7f});
        a = fArrA;
        float[] fArrA2 = a(new float[]{20.0f, 0.02f, 0.75f, 75.0f, 0.05f, 0.6f, 128.0f, 0.0f, 0.8f, 178.0f, 0.04f, 0.65f, 232.0f, 0.01f, 0.85f, 283.0f, 0.05f, 0.6f, 332.0f, 0.02f, 0.7f});
        b = fArrA2;
        c = new cvg(new k23((byte) 17));
        int length = fArrA.length / 3;
        byte b2 = 2;
        String strB0 = edg.B0("// ---- The Diamond's stone (CutStone): what is left under 12 flat cuts, a facet wherever one cut is the lowest, and\n// clear: each facet is a window onto the back of the stone.\n\n// A normal, turned as the face is.\nfloat3 stoneTurned(float3 n) {\n    float3 m = normalize(n);\n    return normalize(float3(m.x * uTurn.x + m.z * uTurn.y, m.y, max(0.02, -m.x * uTurn.y + m.z * uTurn.x)));\n}\n\n// Cut i as a plane: (its lean's x and y, its height over the centre). CutStone.planes.\nfloat3 stoneCut(float i) {\nCUTS\n}\n\n// The same for the back of the stone. CutStone.backPlanes.\nfloat3 stoneBackCut(float i) {\nBACKS\n}\n\n// 1 between a and b, the ends 0.012 soft: a window's side.\nfloat stoneBox(float x, float a, float b) {\n    return smoothstep(a - 0.012, a + 0.012, x) * (1.0 - smoothstep(b - 0.012, b + 0.012, x));\n}\n\n// The back of the stone at q as the facet leaning `lean` over p shows it: its lowest cut and, within half a pixel of an\n// edge (px to a radius), this pixel's share of the cut across it. Each holds the stone's own studio: the face's, plus an\n// upright softbox to the right, a slim one to the left and a dark card between, so two facets side by side never hold the\n// same light and each takes its turn as the face moves. (Loops, here and below, where two or three calls would read\n// plainer: each call is another copy of the studio for the driver to compile, and a first draw waited seconds on them.)\nfloat3 stoneInside(float2 q, float2 lean, float2 p, float lift, float px) {\n    float low = 1000.0;\n    float next = 1000.0;\n    float2 a = float2(0.0);\n    float2 b = float2(0.0);\n    for (int n = 0; n < 7; n++) {\n        float3 c = stoneBackCut(float(n));\n        float z = c.z - dot(c.xy, q);\n        if (z < low) {\n            next = low;\n            b = a;\n            low = z;\n            a = c.xy;\n        } else if (z < next) {\n            next = z;\n            b = c.xy;\n        }\n    }\n    float share = max(0.0, 0.5 - (next - low) / max(length(a - b), 0.001) * px);\n    float3 col = float3(0.0);\n    for (int k = 0; k < 2; k++) {\n        if (k == 1 && share == 0.0) break;\n        float2 back = k == 0 ? a : b;\n        float3 tn = stoneTurned(float3(lean * 0.7 - back * 1.1 + p * 0.3 - float2(0.0, lift), 1.0));\n        float rx = 2.0 * tn.z * tn.x;\n        float soft = (rx - 0.5) / 0.17;\n        float slim = (rx + 0.64) / 0.1;\n        float card = (rx + 0.2) / 0.15;\n        float lit = 0.9 * exp(-(soft * soft)) + 0.55 * exp(-(slim * slim));\n        float3 c = stoneSky(tn) * (1.0 - 0.55 * exp(-(card * card))) + float3(lit);\n        col = k == 0 ? c : mix(col, c, share);\n    }\n    return col;\n}\n\n// The stone's light at p, px pixels to a radius: the lowest cut's facet and, within half a pixel of an edge, this pixel's\n// share of the facet across it. Through a facet, the back of the stone, slid by the facet's lean (it bends the light) and\n// by the turn (the back is deeper), red and blue bent a little apart (the fire; none through the middle's shallow\n// facets, where it would be thinner than a pixel); ice, and a cold floor under what holds no light. On it, the surface's\n// own mirror: little of the light face-on, and in it two hard-edged windows, as glass has.\nfloat3 stone(float2 p, float px) {\n    float low = 1000.0;\n    float next = 1000.0;\n    float3 a = float3(0.0);\n    float3 b = float3(0.0);\n    float ai = 0.0;\n    float bi = 0.0;\n    for (int n = 0; n < 12; n++) {\n        float3 c = stoneCut(float(n));\n        float z = c.z - dot(c.xy, p);\n        if (z < low) {\n            next = low;\n            b = a;\n            bi = ai;\n            low = z;\n            a = c;\n            ai = float(n);\n        } else if (z < next) {\n            next = z;\n            b = c;\n            bi = float(n);\n        }\n    }\n    float share = max(0.0, 0.5 - (next - low) / max(length(a.xy - b.xy), 0.001) * px);\n    float3 col = float3(0.0);\n    for (int k = 0; k < 2; k++) {\n        if (k == 1 && share == 0.0) break;\n        float2 lean = k == 0 ? a.xy : b.xy;\n        float middle = (k == 0 ? ai : bi) < 2.5 ? 1.0 : 0.0;\n        float lift = middle > 0.0 ? 0.3 : 0.2;\n        float2 q = p + lean * 0.22 + float2(uTurn.y * 0.22, 0.0);\n        float2 fire = middle > 0.0 ? float2(0.0) : lean * 0.08;\n        float3 body = float3(0.0);\n        for (int j = 0; j < 3; j++) {\n            float3 c = stoneInside(q + fire * (float(j) - 1.0), lean, p, lift, px);\n            if (j == 0) body.r = c.r;\n            if (j == 1) body.g = c.g;\n            if (j == 2) body.b = c.b;\n        }\n        float shade = 1.0 - smoothstep(0.0, 0.5, dot(body, float3(0.3, 0.6, 0.1)));\n        body = body * float3(0.76, 0.91, 1.0) + float3(0.012, 0.03, 0.085) * shade;\n        float3 tn = stoneTurned(float3(lean * 1.35 + p * 0.3 - float2(0.0, lift), 1.0));\n        float x = 1.0 - tn.z;\n        float mirror = 0.07 + 0.93 * x * x * x * x * x;\n        float rx = 2.0 * tn.z * tn.x;\n        float ry = 2.0 * tn.z * tn.y;\n        float wide = stoneBox(rx, 0.3, 0.5) * stoneBox(ry, -0.8, 0.15);\n        float windows = wide + 0.6 * stoneBox(rx, -0.66, -0.54) * stoneBox(ry, -0.85, 0.05);\n        float3 c = body * (1.0 - mirror) + (stoneSky(tn) + float3(14.0 * windows)) * mirror;\n        col = k == 0 ? c : mix(col, c, share);\n    }\n    return col;\n}", "CUTS", ql2.R0(zsk.b0(0, length), "\n", null, null, new ra(fArrA, length, b2), 30), false);
        int length2 = fArrA2.length / 3;
        d = edg.B0(strB0, "BACKS", ql2.R0(zsk.b0(0, length2), "\n", null, null, new ra(fArrA2, length2, b2), 30), false);
    }

    public static float[] a(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length / 3;
        for (int i = 0; i < length; i++) {
            int i2 = i * 3;
            double d2 = (((double) fArr[i2]) * 3.141592653589793d) / 180.0d;
            int i3 = i2 + 2;
            float f = fArr[i3];
            double d3 = f;
            fArr2[i2] = (float) (Math.cos(d2) * d3);
            int i4 = i2 + 1;
            fArr2[i4] = (float) (Math.sin(d2) * d3);
            fArr2[i3] = f * fArr[i4];
        }
        return fArr2;
    }
}
