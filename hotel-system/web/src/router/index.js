import {createRouter, createWebHistory} from 'vue-router'
import FrontLayout from "@/views/layout/FrontLayout.vue";
import AdminLayout from "@/views/layout/AdminLayout.vue";
import StaffLayout from "@/views/layout/StaffLayout.vue";
import FrontDeskLayout from "@/views/layout/FrontDeskLayout.vue";

const router = createRouter({
    history: createWebHistory(),
    routes: getRoutes()
})

function getRoutes() {
    let defaultRoutes = [
        {
            path: '/',
            name: 'front',
            component: FrontLayout,
            redirect: "/index",
            children: [{
                path: "index",
                name: "index",
                component: () =>
                    import ('../views/front/Index.vue')
            }, {
                path: "editCurrentUser",
                name: "editCurrentUser",
                component: () =>
                    import ('../views/EditCurrentUser.vue')
            }, {
                path: "editPassword",
                name: "front-editPassword",
                component: () =>
                    import ('../views/EditPassword.vue')
            },
                {
                    path: "balanceInfo",
                    name: "front-balanceInfo",
                    component: () =>
                        import ('../views/BalanceInfo.vue')
                },
                {
                    path: 'hotel',
                    name: 'front-hotel',
                    component: () =>
                        import ('../views/front/Hotel.vue')
                },
                {
                    path: 'hotelDetails/:id',
                    name: 'front-hotelDetails',
                    component: () => import('../views/front/HotelDetails.vue')
                },
                {
                    path: 'roomType',
                    name: 'front-roomType',
                    component: () =>
                        import ('../views/front/RoomType.vue')
                },
                {
                    path: 'roomTypeDetail/:id',
                    name: 'front-roomTypeDetail',
                    component: () => import('../views/front/RoomTypeDetail.vue')
                },
                {
                    path: 'orderInfo',
                    name: 'front-orderInfo',
                    component: () =>
                        import ('../views/front/OrderInfo.vue')
                },
                {
                    path: 'notice',
                    name: 'front-notice',
                    component: () =>
                        import ('../views/front/Notice.vue')
                },
                {
                    path: 'personalCenter',
                    name: 'personalCenter',
                    component: () => import('../views/front/PersonalCenter.vue')
                },
                {
                    path: 'ai',
                    name: 'front-ai',
                    component: () => import('../views/front/Ai.vue')
                },
                {
                    path: 'location',
                    name: 'front-location',
                    component: () => import('../views/front/Location.vue')
                },
            ]
        },
        {
            path: '/admin',
            name: 'admin',
            component: AdminLayout,
            redirect: "/admin/home",
            children: [{
                path: "home",
                name: "admin-home",
                component: () =>
                    import ('../views/admin/Home.vue')
            },
                {
                    path: 'editCurrentUser',
                    name: 'admin-editCurrentUser',
                    component: () =>
                        import ('../views/EditCurrentUser.vue')
                },
                {
                    path: 'editPassword',
                    name: 'admin-editPassword',
                    component: () =>
                        import ('../views/EditPassword.vue')
                },
                {
                    path: 'admin',
                    name: 'Admin',
                    component: () =>
                        import ('../views/admin/AdminManage.vue')
                },

                {
                    path: 'hotel',
                    name: 'admin-hotel',
                    component: () =>
                        import ('../views/admin/HotelManage.vue')
                },
                {
                    path: 'stayHistory',
                    name: 'admin-stayHistory',
                    component: () =>
                        import ('../views/admin/StayHistoryManage.vue')
                },
                {
                    path: 'roomType',
                    name: 'admin-roomType',
                    component: () =>
                        import ('../views/admin/RoomTypeManage.vue')
                }
                ,
                {
                    path: 'room',
                    name: 'admin-room',
                    component: () =>
                        import ('../views/admin/RoomManage.vue')
                }
                ,
                {
                    path: 'roomPrices',
                    name: 'admin-roomPrices',
                    component: () =>
                        import ('../views/admin/RoomPricesManage.vue')
                }
                ,
                {
                    path: 'operation',
                    name: 'admin-operation',
                    component: () =>
                        import ('../views/admin/Operation.vue')
                }
                ,

                {
                    path: 'orderInfo',
                    name: 'admin-orderInfo',
                    component: () =>
                        import ('../views/admin/OrderInfoManage.vue')
                }
                ,
                {
                    path: 'payment',
                    name: 'admin-payment',
                    component: () =>
                        import ('../views/admin/PaymentManage.vue')
                }
                ,
                {
                    path: 'refund',
                    name: 'admin-refund',
                    component: () =>
                        import ('../views/admin/RefundManage.vue')
                }
                ,
                {
                    path: 'visitor',
                    name: 'admin-visitor',
                    component: () =>
                        import ('../views/admin/VisitorManage.vue')
                }
                ,
                {
                    path: 'notice',
                    name: 'admin-notice',
                    component: () =>
                        import ('../views/admin/NoticeManage.vue')
                }
                ,
                {
                    path: 'repair',
                    name: 'admin-repair',
                    component: () =>
                        import ('../views/admin/RepairManage.vue')
                }
                ,
                {
                    path: 'cleanRequest',
                    name: 'admin-cleanRequest',
                    component: () =>
                        import ('../views/admin/CleanRequestManage.vue')
                }
                ,
                {
                    path: 'user',
                    name: 'admin-user',
                    component: () =>
                        import ('../views/admin/UserManage.vue')
                },
                {
                    path: 'ai',
                    name: 'admin-ai',
                    component: () =>
                        import ('../views/front/Ai.vue')
                }

            ]
        },
        {
            path: '/frontdesk',
            name: 'frontdesk',
            component: FrontDeskLayout,
            redirect: "/frontdesk/operation",
            children: [{
                path: "home",
                name: "frontdesk-home",
                component: () =>
                    import ('../views/frontdesk/Home.vue')
            }, {
                path: "editCurrentUser",
                name: "frontdesk-editCurrentUser",
                component: () =>
                    import ('../views/EditCurrentUser.vue')
            }, {
                path: "editPassword",
                name: "frontdesk-editPassword",
                component: () =>
                    import ('../views/EditPassword.vue')
            } ,
                {
                    path: 'operation',
                    name: 'frontdesk-operation',
                    component: () =>
                        import ('../views/frontdesk/Operation.vue')
                },
                {
                    path: 'roomType',
                    name: 'frontdesk-roomType',
                    component: () =>
                        import ('../views/frontdesk/RoomType.vue')
                },
                {
                    path: 'roomPrices',
                    name: 'frontdesk-roomPrices',
                    component: () =>
                        import ('../views/frontdesk/RoomPrices.vue')
                },
                {
                    path: 'room',
                    name: 'frontdesk-room',
                    component: () =>
                        import ('../views/frontdesk/Room.vue')
                }
                ,
                {
                    path: 'orderInfo',
                    name: 'frontdesk-orderInfo',
                    component: () =>
                        import ('../views/frontdesk/OrderInfo.vue')
                }
                ,
                {
                    path: 'payment',
                    name: 'frontdesk-payment',
                    component: () =>
                        import ('../views/frontdesk/Payment.vue')
                }
                ,
                {
                    path: 'refund',
                    name: 'frontdesk-refund',
                    component: () =>
                        import ('../views/frontdesk/Refund.vue')
                }
                ,
                {
                    path: 'notice',
                    name: 'frontdesk-notice',
                    component: () =>
                        import ('../views/frontdesk/Notice.vue')
                }
                ,
                {
                    path: 'visitor',
                    name: 'frontdesk-visitor',
                    component: () =>
                        import ('../views/frontdesk/Visitor.vue')
                }
                ,
                {
                    path: 'user',
                    name: 'frontdesk-user',
                    component: () =>
                        import ('../views/frontdesk/User.vue')
                },
                {
                    path: 'ai',
                    name: 'frontdesk-ai',
                    component: () =>
                        import ('../views/front/Ai.vue')
                }
            ]
        },
        {
            path: '/staff',
            name: 'staff',
            component: StaffLayout,
            redirect: "/staff/repair",
            children: [{
                path: "home",
                name: "staff-home",
                component: () =>
                    import ('../views/staff/Home.vue')
            }, {
                path: "editCurrentUser",
                name: "staff-editCurrentUser",
                component: () =>
                    import ('../views/EditCurrentUser.vue')
            }, {
                path: "editPassword",
                name: "staff-editPassword",
                component: () =>
                    import ('../views/EditPassword.vue')
            } ,
                {
                    path: 'repair',
                    name: 'staff-repair',
                    component: () =>
                        import ('../views/staff/Repair.vue')
                }
                ,
                {
                    path: 'cleanRequest',
                    name: 'staff-cleanRequest',
                    component: () =>
                        import ('../views/staff/CleanRequest.vue')
                },
                {
                    path: 'ai',
                    name: 'staff-ai',
                    component: () =>
                        import ('../views/front/Ai.vue')
                }
            ]
        },
        {
            path: "/login",
            name: "login",
            component: () =>
                import ('../views/Login.vue')
        }, {
            path: "/register",
            name: "register",
            component: () =>
                import ('../views/Register.vue')
        }, {
            path: "/retrievePassword",
            name: "front-retrievePassword",
            component: () =>
                import ('../views/RetrievePassword.vue')
        }];
    defaultRoutes.push({
        path: '/:pathMatch(.*)*',
        name: 'NotFound',
        meta: {
            name: ''
        },
        component: () => import ('../views/404.vue')
    })
    console.log('getDynamicRoutes', defaultRoutes)
    return defaultRoutes;
}

router.beforeEach((to, from, next) => {
    next();
});
export default router
