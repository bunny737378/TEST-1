package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sw6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;

    public /* synthetic */ sw6(int i, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ea A[SYNTHETIC] */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        int length;
        int i;
        long j;
        l42 l42Var;
        char cCharAt;
        byte b = this.q;
        woi woiVar = woi.a;
        int i2 = this.u;
        int i3 = this.t;
        switch (b) {
            case 0:
                q0h q0hVar = (q0h) obj;
                if (i3 < 0 || i2 < 0) {
                    m17.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i2 + " respectively.");
                }
                int iG = 0;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = iG + 1;
                    long j2 = q0hVar.y;
                    l42 l42Var2 = q0hVar.u;
                    int iG2 = h5h.g(j2);
                    long j3 = q0hVar.y;
                    if (iG2 <= i5) {
                        iG = h5h.g(j3);
                        length = 0;
                        for (int i6 = 0; i6 < i2; i6++) {
                            i = length + 1;
                            j = q0hVar.y;
                            l42Var = q0hVar.u;
                            if (h5h.f(j) + i < l42Var.length()) {
                                length = l42Var.length() - h5h.f(q0hVar.y);
                                dq4.s(q0hVar, h5h.f(q0hVar.y), h5h.f(q0hVar.y) + length);
                                dq4.s(q0hVar, h5h.g(q0hVar.y) - iG, h5h.g(q0hVar.y));
                            } else {
                                cCharAt = l42Var.charAt((h5h.f(q0hVar.y) + i) - 1);
                                char cCharAt2 = l42Var.charAt(h5h.f(q0hVar.y) + i);
                                if (Character.isHighSurrogate(cCharAt) || !Character.isLowSurrogate(cCharAt2)) {
                                    length = i;
                                } else {
                                    length += 2;
                                }
                            }
                            break;
                        }
                        dq4.s(q0hVar, h5h.f(q0hVar.y), h5h.f(q0hVar.y) + length);
                        dq4.s(q0hVar, h5h.g(q0hVar.y) - iG, h5h.g(q0hVar.y));
                    } else {
                        iG = (Character.isHighSurrogate(l42Var2.charAt((h5h.g(j3) - i5) + (-1))) && Character.isLowSurrogate(l42Var2.charAt(h5h.g(q0hVar.y) - i5))) ? iG + 2 : i5;
                    }
                    break;
                }
                length = 0;
                while (i6 < i2) {
                    i = length + 1;
                    j = q0hVar.y;
                    l42Var = q0hVar.u;
                    if (h5h.f(j) + i < l42Var.length()) {
                        length = l42Var.length() - h5h.f(q0hVar.y);
                        dq4.s(q0hVar, h5h.f(q0hVar.y), h5h.f(q0hVar.y) + length);
                        dq4.s(q0hVar, h5h.g(q0hVar.y) - iG, h5h.g(q0hVar.y));
                    } else {
                        cCharAt = l42Var.charAt((h5h.f(q0hVar.y) + i) - 1);
                        char cCharAt3 = l42Var.charAt(h5h.f(q0hVar.y) + i);
                        if (Character.isHighSurrogate(cCharAt)) {
                            length = i;
                        } else {
                            length = i;
                        }
                    }
                    break;
                }
                dq4.s(q0hVar, h5h.f(q0hVar.y), h5h.f(q0hVar.y) + length);
                dq4.s(q0hVar, h5h.g(q0hVar.y) - iG, h5h.g(q0hVar.y));
                break;
            case 1:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i3), "tv_id", false);
                kadVar.e(Integer.valueOf(i2), "page", false);
                break;
            case 2:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(Integer.valueOf(i3), "movie_id", false);
                kadVar2.e(Integer.valueOf(i2), "page", false);
                break;
            case 3:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.c("Cache-Control", "no-cache");
                kadVar3.e(Integer.valueOf(i3), "page", false);
                kadVar3.e(Integer.valueOf(i2), "limit", false);
                kadVar3.e("images", "extended", false);
                break;
            case 4:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.c("Cache-Control", "no-cache");
                kadVar4.e(Integer.valueOf(i3), "page", false);
                kadVar4.e(Integer.valueOf(i2), "limit", false);
                kadVar4.e("full", "extended", false);
                break;
            case 5:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.c("Cache-Control", "no-cache");
                kadVar5.e(Integer.valueOf(i3), "page", false);
                kadVar5.e(Integer.valueOf(i2), "limit", false);
                kadVar5.e("full", "extended", false);
                break;
            case 6:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.c("Cache-Control", "no-cache");
                kadVar6.d("me", "id", false);
                kadVar6.d("all", "comment_type", false);
                kadVar6.d("all", "type", false);
                kadVar6.e("full,images", "extended", false);
                kadVar6.e(cg5.g(i3, kadVar6, "page", false, i2), "limit", false);
                break;
            case 7:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.c("Cache-Control", "no-cache");
                kadVar7.e(Integer.valueOf(i3), "page", false);
                kadVar7.e(Integer.valueOf(i2), "limit", false);
                kadVar7.e("progress", "extended", false);
                break;
            case 8:
                kad kadVar8 = (kad) obj;
                kadVar8.getClass();
                kadVar8.c("Cache-Control", "no-cache");
                kadVar8.e(Integer.valueOf(i3), "page", false);
                kadVar8.e(Integer.valueOf(i2), "limit", false);
                kadVar8.e("full,metadata", "extended", false);
                break;
            case 9:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.c("Cache-Control", "no-cache");
                kadVar9.e(Integer.valueOf(i3), "page", false);
                kadVar9.e(Integer.valueOf(i2), "limit", false);
                kadVar9.e("full", "extended", false);
                break;
            case 10:
                kad kadVar10 = (kad) obj;
                kadVar10.getClass();
                kadVar10.c("Cache-Control", "no-cache");
                kadVar10.e(Integer.valueOf(i3), "page", false);
                kadVar10.e(Integer.valueOf(i2), "limit", false);
                kadVar10.e("full", "extended", false);
                break;
            case 11:
                kad kadVar11 = (kad) obj;
                kadVar11.getClass();
                kadVar11.c("Cache-Control", "no-cache");
                kadVar11.e(Integer.valueOf(i3), "page", false);
                kadVar11.e(Integer.valueOf(i2), "limit", false);
                kadVar11.e("full,metadata", "extended", false);
                break;
            case 12:
                kad kadVar12 = (kad) obj;
                kadVar12.getClass();
                kadVar12.c("Cache-Control", "no-cache");
                kadVar12.e(Integer.valueOf(i3), "page", false);
                kadVar12.e(Integer.valueOf(i2), "limit", false);
                kadVar12.e("full", "extended", false);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar13 = (kad) obj;
                kadVar13.getClass();
                kadVar13.c("Cache-Control", "no-cache");
                kadVar13.e(Integer.valueOf(i3), "page", false);
                kadVar13.e(Integer.valueOf(i2), "limit", false);
                break;
            case 14:
                kad kadVar14 = (kad) obj;
                kadVar14.getClass();
                kadVar14.c("Cache-Control", "no-cache");
                kadVar14.d("me", "id", false);
                kadVar14.d("all", "type", false);
                kadVar14.e(cg5.g(i3, kadVar14, "page", false, i2), "limit", false);
                kadVar14.e("images", "extended", false);
                break;
            case 15:
                kad kadVar15 = (kad) obj;
                kadVar15.getClass();
                kadVar15.c("Cache-Control", "no-cache");
                kadVar15.e(Integer.valueOf(i3), "page", false);
                kadVar15.e(Integer.valueOf(i2), "limit", false);
                kadVar15.e("full", "extended", false);
                break;
            case 16:
                kad kadVar16 = (kad) obj;
                kadVar16.getClass();
                kadVar16.c("Cache-Control", "no-cache");
                kadVar16.e(Integer.valueOf(i3), "page", false);
                kadVar16.e(Integer.valueOf(i2), "limit", false);
                kadVar16.e("full", "extended", false);
                break;
            case 17:
                kad kadVar17 = (kad) obj;
                kadVar17.getClass();
                kadVar17.c("Cache-Control", "no-cache");
                kadVar17.e(Integer.valueOf(i3), "page", false);
                kadVar17.e(Integer.valueOf(i2), "limit", false);
                kadVar17.e("full", "extended", false);
                break;
            case 18:
                kad kadVar18 = (kad) obj;
                kadVar18.getClass();
                kadVar18.c("Cache-Control", "no-cache");
                kadVar18.e(Integer.valueOf(i3), "page", false);
                kadVar18.e(Integer.valueOf(i2), "limit", false);
                kadVar18.e("full", "extended", false);
                break;
            case 19:
                kad kadVar19 = (kad) obj;
                kadVar19.e(cg5.h(kadVar19, i3, "page", false, i2), "limit", false);
                break;
            default:
                kad kadVar20 = (kad) obj;
                kadVar20.e(cg5.h(kadVar20, i3, "page", false, i2), "limit", false);
                break;
        }
        return woiVar;
    }
}
