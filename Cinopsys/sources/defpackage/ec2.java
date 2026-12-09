package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ec2 implements sv5 {
    public static final ec2 a;
    private static final i9e descriptor;

    static {
        ec2 ec2Var = new ec2();
        a = ec2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.CinopsysBackup", ec2Var, 21);
        zlbVar.l("version", true);
        zlbVar.l("platform", true);
        zlbVar.l("appVersion", false);
        zlbVar.l("createdAt", false);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("customLists", true);
        zlbVar.l("customListItems", true);
        zlbVar.l("notes", true);
        zlbVar.l("hiddenItems", true);
        zlbVar.l("collectedItems", true);
        zlbVar.l("favouriteItems", true);
        zlbVar.l("likedLists", true);
        zlbVar.l("watchHistory", true);
        zlbVar.l("customMediaImages", true);
        zlbVar.l("userComments", true);
        zlbVar.l("ownerSlug", true);
        zlbVar.l("syncQueue", true);
        zlbVar.l("dbRecreatedAt", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = gc2.v;
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, ocgVar, ocgVar, ocgVar, zj7VarArr[4].getValue(), zj7VarArr[5].getValue(), zj7VarArr[6].getValue(), zj7VarArr[7].getValue(), zj7VarArr[8].getValue(), zj7VarArr[9].getValue(), zj7VarArr[10].getValue(), zj7VarArr[11].getValue(), zj7VarArr[12].getValue(), zj7VarArr[13].getValue(), zj7VarArr[14].getValue(), zj7VarArr[15].getValue(), zj7VarArr[16].getValue(), zj7VarArr[17].getValue(), rn3.C(ocgVar), zj7VarArr[19].getValue(), rn3.C(hg8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        List list;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = gc2.v;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        Long l = null;
        int i2 = 0;
        List list7 = null;
        List list8 = null;
        List list9 = null;
        List list10 = null;
        List list11 = null;
        String str = null;
        List list12 = null;
        boolean z = true;
        int iT = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        List list13 = null;
        List list14 = null;
        List list15 = null;
        List list16 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    list5 = list5;
                    list2 = list2;
                    break;
                case 0:
                    list = list5;
                    iT = h13VarC.t(i9eVar, 0);
                    i2 |= 1;
                    list5 = list;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 1:
                    list2 = list2;
                    list4 = list4;
                    strO = h13VarC.o(i9eVar, 1);
                    i2 |= 2;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 2:
                    list2 = list2;
                    list4 = list4;
                    strO2 = h13VarC.o(i9eVar, 2);
                    i2 |= 4;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 3:
                    list2 = list2;
                    list4 = list4;
                    strO3 = h13VarC.o(i9eVar, 3);
                    i2 |= 8;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 4:
                    list = list5;
                    list13 = (List) h13VarC.s(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list13);
                    i2 |= 16;
                    list5 = list;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 5:
                    list = list5;
                    list14 = (List) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list14);
                    i2 |= 32;
                    list5 = list;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 6:
                    list = list5;
                    list15 = (List) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list15);
                    i2 |= 64;
                    list5 = list;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 7:
                    list = list5;
                    list16 = (List) h13VarC.s(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list16);
                    i2 |= 128;
                    list5 = list;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 8:
                    list2 = list2;
                    list4 = list4;
                    list5 = (List) h13VarC.s(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list5);
                    i2 |= 256;
                    list4 = list4;
                    list2 = list2;
                    break;
                case 9:
                    list4 = (List) h13VarC.s(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list4);
                    i2 |= 512;
                    list5 = list5;
                    list2 = list2;
                    break;
                case 10:
                    list4 = list4;
                    list5 = list5;
                    list3 = (List) h13VarC.s(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list3);
                    i2 |= 1024;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 11:
                    list4 = list4;
                    list5 = list5;
                    list2 = (List) h13VarC.s(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list2);
                    i2 |= 2048;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 12:
                    list4 = list4;
                    list5 = list5;
                    list6 = (List) h13VarC.s(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list6);
                    i2 |= 4096;
                    list5 = list5;
                    list4 = list4;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list4 = list4;
                    list5 = list5;
                    list7 = (List) h13VarC.s(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list7);
                    i2 |= 8192;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 14:
                    list4 = list4;
                    list5 = list5;
                    list8 = (List) h13VarC.s(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list8);
                    i2 |= 16384;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 15:
                    list9 = (List) h13VarC.s(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list9);
                    i = 32768;
                    i2 |= i;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 16:
                    list10 = (List) h13VarC.s(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list10);
                    i = 65536;
                    i2 |= i;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 17:
                    list11 = (List) h13VarC.s(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list11);
                    i = 131072;
                    i2 |= i;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 18:
                    str = (String) h13VarC.y(i9eVar, 18, ocg.a, str);
                    i = 262144;
                    i2 |= i;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 19:
                    list12 = (List) h13VarC.s(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list12);
                    i = 524288;
                    i2 |= i;
                    list5 = list5;
                    list4 = list4;
                    break;
                case 20:
                    l = (Long) h13VarC.y(i9eVar, 20, hg8.a, l);
                    i = 1048576;
                    i2 |= i;
                    list5 = list5;
                    list4 = list4;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        List list17 = list2;
        List list18 = list5;
        List list19 = list13;
        h13VarC.a(i9eVar);
        String str2 = str;
        List list20 = list12;
        List list21 = list15;
        List list22 = list10;
        return new gc2(i2, iT, strO, strO2, strO3, list19, list14, list21, list16, list18, list4, list3, list17, list6, list7, list8, list9, list22, list11, str2, list20, l);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0216  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        List list2;
        List list3;
        List list4;
        gc2 gc2Var = (gc2) obj;
        gc2Var.getClass();
        Long l = gc2Var.u;
        List list5 = gc2Var.t;
        String str = gc2Var.s;
        List list6 = gc2Var.r;
        List list7 = gc2Var.q;
        List list8 = gc2Var.p;
        List list9 = gc2Var.o;
        List list10 = gc2Var.n;
        List list11 = gc2Var.m;
        List list12 = gc2Var.l;
        List list13 = gc2Var.k;
        List list14 = gc2Var.j;
        List list15 = gc2Var.i;
        String str2 = gc2Var.b;
        int i = gc2Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = gc2.v;
        if (i13VarC.f(i9eVar) || i != 4) {
            i13VarC.v(0, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str2, "android")) {
            i13VarC.w(i9eVar, 1, str2);
        }
        String str3 = gc2Var.c;
        List list16 = gc2Var.h;
        List list17 = gc2Var.g;
        List list18 = gc2Var.f;
        List list19 = gc2Var.e;
        i13VarC.w(i9eVar, 2, str3);
        i13VarC.w(i9eVar, 3, gc2Var.d);
        boolean zF = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF || !e77.i(list19, mp4Var)) {
            i13VarC.o(i9eVar, 4, (id7) zj7VarArr[r3].getValue(), list19);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list18, mp4Var)) {
            i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list18);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list17, mp4Var)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list17);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list16, mp4Var)) {
            i13VarC.o(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list16);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list15, mp4Var)) {
            i13VarC.o(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list15);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list14, mp4Var)) {
            i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list14);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list13, mp4Var)) {
            i13VarC.o(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list13);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list12, mp4Var)) {
            i13VarC.o(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list12);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list11, mp4Var)) {
            i13VarC.o(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list11);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list10, mp4Var)) {
            i13VarC.o(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list10);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list9, mp4Var)) {
            i13VarC.o(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list9);
        }
        if (!i13VarC.f(i9eVar)) {
            list = list8;
            if (!e77.i(list, mp4Var)) {
            }
            if (i13VarC.f(i9eVar)) {
                list2 = list7;
                if (!e77.i(list2, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    list3 = list6;
                    if (!e77.i(list3, mp4Var)) {
                    }
                    if (i13VarC.f(i9eVar) || str != null) {
                        i13VarC.z(i9eVar, 18, ocg.a, str);
                    }
                    if (i13VarC.f(i9eVar)) {
                        list4 = list5;
                        if (!e77.i(list4, mp4Var)) {
                        }
                        if (i13VarC.f(i9eVar) || l != null) {
                            i13VarC.z(i9eVar, 20, hg8.a, l);
                        }
                        i13VarC.a(i9eVar);
                    }
                    list4 = list5;
                    i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
                    if (i13VarC.f(i9eVar)) {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    } else {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    }
                    i13VarC.a(i9eVar);
                }
                list3 = list6;
                i13VarC.o(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list3);
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 18, ocg.a, str);
                } else {
                    i13VarC.z(i9eVar, 18, ocg.a, str);
                }
                if (i13VarC.f(i9eVar)) {
                    list4 = list5;
                    if (!e77.i(list4, mp4Var)) {
                    }
                    if (i13VarC.f(i9eVar)) {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    } else {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    }
                    i13VarC.a(i9eVar);
                }
                list4 = list5;
                i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                } else {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                }
                i13VarC.a(i9eVar);
            }
            list2 = list7;
            i13VarC.o(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list2);
            if (i13VarC.f(i9eVar)) {
                list3 = list6;
                if (!e77.i(list3, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 18, ocg.a, str);
                } else {
                    i13VarC.z(i9eVar, 18, ocg.a, str);
                }
                if (i13VarC.f(i9eVar)) {
                    list4 = list5;
                    if (!e77.i(list4, mp4Var)) {
                    }
                    if (i13VarC.f(i9eVar)) {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    } else {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    }
                    i13VarC.a(i9eVar);
                }
                list4 = list5;
                i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                } else {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                }
                i13VarC.a(i9eVar);
            }
            list3 = list6;
            i13VarC.o(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list3);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            } else {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            }
            if (i13VarC.f(i9eVar)) {
                list4 = list5;
                if (!e77.i(list4, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                } else {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                }
                i13VarC.a(i9eVar);
            }
            list4 = list5;
            i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            } else {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            }
            i13VarC.a(i9eVar);
        }
        list = list8;
        i13VarC.o(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
        if (i13VarC.f(i9eVar)) {
            list2 = list7;
            if (!e77.i(list2, mp4Var)) {
            }
            if (i13VarC.f(i9eVar)) {
                list3 = list6;
                if (!e77.i(list3, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 18, ocg.a, str);
                } else {
                    i13VarC.z(i9eVar, 18, ocg.a, str);
                }
                if (i13VarC.f(i9eVar)) {
                    list4 = list5;
                    if (!e77.i(list4, mp4Var)) {
                    }
                    if (i13VarC.f(i9eVar)) {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    } else {
                        i13VarC.z(i9eVar, 20, hg8.a, l);
                    }
                    i13VarC.a(i9eVar);
                }
                list4 = list5;
                i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                } else {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                }
                i13VarC.a(i9eVar);
            }
            list3 = list6;
            i13VarC.o(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list3);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            } else {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            }
            if (i13VarC.f(i9eVar)) {
                list4 = list5;
                if (!e77.i(list4, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                } else {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                }
                i13VarC.a(i9eVar);
            }
            list4 = list5;
            i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            } else {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            }
            i13VarC.a(i9eVar);
        }
        list2 = list7;
        i13VarC.o(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list2);
        if (i13VarC.f(i9eVar)) {
            list3 = list6;
            if (!e77.i(list3, mp4Var)) {
            }
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            } else {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            }
            if (i13VarC.f(i9eVar)) {
                list4 = list5;
                if (!e77.i(list4, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                } else {
                    i13VarC.z(i9eVar, 20, hg8.a, l);
                }
                i13VarC.a(i9eVar);
            }
            list4 = list5;
            i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            } else {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            }
            i13VarC.a(i9eVar);
        }
        list3 = list6;
        i13VarC.o(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list3);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        } else {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        }
        if (i13VarC.f(i9eVar)) {
            list4 = list5;
            if (!e77.i(list4, mp4Var)) {
            }
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            } else {
                i13VarC.z(i9eVar, 20, hg8.a, l);
            }
            i13VarC.a(i9eVar);
        }
        list4 = list5;
        i13VarC.o(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 20, hg8.a, l);
        } else {
            i13VarC.z(i9eVar, 20, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
