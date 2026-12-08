package com.zkcarl.zhitang.data.food

import com.zkcarl.zhitang.data.journal.JournalFoodInput

/**
 * Everyday foods people cook or buy without a barcode: steamed buns, porridge,
 * dumplings. Numbers are per 100 g; GI is a published average.
 */
internal object HomeStapleFoods {
    const val KEY_PREFIX = "home:"

    fun entries(language: String): List<CommonFoods.Entry> = staples.map { staple ->
        val name = staple.name(language)
        CommonFoods.Entry(
            item = staple.toFoodItem(name),
            localName = FoodSearch.IndexedName(name),
            englishName = staple.en.takeIf { language != "en" }?.let { FoodSearch.IndexedName(it) }
        )
    }

    fun libraryInputs(language: String): List<JournalFoodInput> =
        staples.mapIndexed { index, staple ->
            val name = staple.name(language)
            staple.toFoodItem(name).toLibraryInput(sortOrder = 100 + index).copy(isBuiltIn = true)
        }

    private data class Staple(
        val key: String,
        val carbs: Float,
        val protein: Float,
        val fat: Float,
        val fiber: Float,
        val kcal: Float,
        val gi: Int,
        val category: FoodCategory,
        val portions: List<FoodPortion>,
        val en: String,
        val zh: String,
        val liquid: Boolean = false
    ) {
        fun name(language: String): String = if (language == "zh") zh else en

        fun toFoodItem(name: String): FoodItem = FoodItem(
            key = KEY_PREFIX + key,
            source = FoodSource.COMMON,
            name = name,
            referenceGrams = 100f,
            carbs = carbs,
            protein = protein,
            fat = fat,
            fiber = fiber,
            kcal = kcal,
            portions = portions,
            isLiquid = liquid,
            absorptionMinutes = GlycemicIndex.absorptionMinutes(gi),
            gi = gi,
            category = category
        )
    }

    private val staples: List<Staple> = listOf(
        staple("white_rice", 26.0f, 2.6f, 0.3f, 0.3f, 116f, 83, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Steamed white rice", "米饭"),
        staple("congee", 7.5f, 0.8f, 0.1f, 0.1f, 34f, 69, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Rice porridge", "白粥"),
        staple("millet_congee", 8.4f, 1.2f, 0.3f, 0.3f, 41f, 61, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Millet porridge", "小米粥"),
        staple("mantou", 47.0f, 7.8f, 1.0f, 1.5f, 223f, 88, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 70f)), "Steamed bun", "馒头"),
        staple("huajuan", 46.0f, 7.5f, 1.8f, 1.4f, 226f, 85, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 70f)), "Flower roll", "花卷"),
        staple("youtiao", 51.0f, 6.9f, 17.6f, 1.2f, 386f, 74, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 70f)), "Fried dough stick", "油条"),
        staple("shaobing", 44.0f, 8.0f, 12.0f, 1.8f, 320f, 79, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Sesame flatbread", "烧饼"),
        staple("baozi_pork", 28.0f, 8.5f, 6.5f, 1.2f, 205f, 50, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Pork steamed bun", "猪肉包子"),
        staple("jiaozi", 20.0f, 8.0f, 6.0f, 1.0f, 168f, 52, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 25f)), "Boiled dumplings", "饺子"),
        staple("wonton", 18.0f, 6.5f, 4.0f, 0.6f, 135f, 45, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 20f)), "Wonton", "馄饨"),
        staple("shengjian", 24.0f, 8.0f, 9.0f, 1.0f, 210f, 55, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 40f)), "Pan-fried bun", "生煎包"),
        staple("guotie", 22.0f, 7.5f, 8.0f, 1.0f, 190f, 55, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 30f)), "Potsticker", "锅贴"),
        staple("zongzi", 34.0f, 6.0f, 5.0f, 1.5f, 210f, 78, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 120f)), "Rice dumpling", "粽子"),
        staple("tangyuan", 33.0f, 3.5f, 4.5f, 0.8f, 185f, 69, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 30f)), "Glutinous rice ball", "汤圆"),
        staple("moon_cake", 55.0f, 6.0f, 16.0f, 1.5f, 390f, 65, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Mooncake", "月饼"),
        staple("wheat_noodles", 25.0f, 4.5f, 0.6f, 1.0f, 124f, 40, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Boiled wheat noodles", "面条（煮）"),
        staple("chaomian", 25.0f, 6.0f, 7.0f, 1.2f, 188f, 54, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Fried noodles", "炒面"),
        staple("hefen", 20.0f, 1.5f, 0.3f, 0.4f, 90f, 40, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Rice noodle sheets", "河粉"),
        staple("cheung_fun", 18.0f, 2.0f, 1.5f, 0.4f, 95f, 40, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Rice noodle roll", "肠粉"),
        staple("liangpi", 20.0f, 3.0f, 1.5f, 0.6f, 108f, 50, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Cold skin noodles", "凉皮"),
        staple("fen_tiao", 25.0f, 0.5f, 0.1f, 0.3f, 104f, 48, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Sweet potato noodles", "粉条（熟）"),
        staple("steamed_sweet_potato", 20.1f, 1.6f, 0.2f, 1.6f, 89f, 61, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.PIECE, 150f)), "Steamed sweet potato", "蒸红薯"),
        staple("steamed_corn", 19.0f, 3.3f, 1.2f, 2.0f, 96f, 52, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.PIECE, 180f)), "Boiled corn", "煮玉米"),
        staple("steamed_potato", 17.2f, 1.8f, 0.1f, 0.7f, 77f, 66, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.PIECE, 150f)), "Steamed potato", "蒸土豆"),
        staple("wowotou", 36.0f, 7.5f, 1.5f, 4.5f, 180f, 50, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Corn bun", "窝头"),
        staple("jianbing", 32.0f, 8.0f, 8.0f, 1.2f, 232f, 60, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 150f)), "Savoury crepe", "煎饼"),
        staple("soy_milk_fresh", 1.5f, 3.0f, 1.6f, 0.2f, 31f, 34, FoodCategory.BEVERAGE, listOf(FoodPortion(FoodPortionKind.GLASS, 250f)), "Fresh soy milk", "豆浆", liquid = true),
        staple("tofu_pudding", 2.0f, 5.5f, 1.5f, 0.3f, 45f, 15, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Tofu pudding", "豆腐脑"),
        staple("mapo_tofu", 6.0f, 8.0f, 9.0f, 0.8f, 138f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Mapo tofu", "麻婆豆腐"),
        staple("egg_tomato", 5.0f, 7.0f, 8.0f, 0.8f, 120f, 30, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Tomato and egg", "西红柿炒蛋"),
        staple("kung_pao_chicken", 8.0f, 14.0f, 12.0f, 1.0f, 196f, 35, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Kung pao chicken", "宫保鸡丁"),
        staple("braised_pork", 4.0f, 14.0f, 28.0f, 0.2f, 325f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 100f)), "Braised pork", "红烧肉"),
        staple("tea_egg", 2.0f, 13.0f, 10.5f, 0.0f, 154f, 15, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.PIECE, 50f)), "Tea egg", "茶叶蛋"),
        staple("pickled_veg", 3.0f, 1.5f, 0.3f, 1.8f, 20f, 15, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 50f)), "Pickled vegetables", "咸菜"),
        staple("green_bean_soup", 8.0f, 1.8f, 0.3f, 1.5f, 42f, 38, FoodCategory.BEVERAGE, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Mung bean soup", "绿豆汤", liquid = true),
        staple("red_bean_soup", 14.0f, 2.5f, 0.4f, 2.0f, 70f, 45, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Red bean soup", "红豆汤", liquid = true),
        staple("babao_zhou", 12.0f, 2.0f, 0.8f, 0.8f, 62f, 65, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Eight-treasure porridge", "八宝粥"),
        staple("roujiamo", 30.0f, 12.0f, 12.0f, 1.5f, 276f, 72, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 180f)), "Roujiamo", "肉夹馍"),
        staple("pidan_porridge", 8.0f, 3.0f, 1.5f, 0.2f, 58f, 60, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Century-egg pork porridge", "皮蛋瘦肉粥"),
        staple("pumpkin_porridge", 10.0f, 1.0f, 0.2f, 0.8f, 46f, 62, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Pumpkin porridge", "南瓜粥"),
        staple("cornmeal_porridge", 9.0f, 1.2f, 0.4f, 0.5f, 44f, 61, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Cornmeal porridge", "玉米糁粥"),
        staple("cilifan", 32.0f, 6.0f, 8.0f, 1.0f, 224f, 70, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 180f)), "Glutinous rice roll", "粢饭团"),
        staple("shouzhua_bing", 38.0f, 6.0f, 14.0f, 1.2f, 302f, 72, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 120f)), "Hand-grabbed pancake", "手抓饼"),
        staple("scallion_pancake", 40.0f, 6.0f, 16.0f, 1.5f, 328f, 70, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Scallion pancake", "葱油饼"),
        staple("luobing", 44.0f, 7.0f, 8.0f, 1.5f, 276f, 68, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Griddle pancake", "烙饼"),
        staple("jianbing_guozi", 30.0f, 8.0f, 12.0f, 1.0f, 260f, 65, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 180f)), "Jianbing wrap", "煎饼果子"),
        staple("spring_roll", 28.0f, 6.0f, 12.0f, 1.5f, 244f, 60, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 40f)), "Spring roll", "春卷"),
        staple("egg_fried_rice", 28.0f, 6.0f, 8.0f, 0.8f, 208f, 78, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Egg fried rice", "蛋炒饭"),
        staple("yangzhou_fried_rice", 26.0f, 7.0f, 8.0f, 0.8f, 204f, 75, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Yangzhou fried rice", "扬州炒饭"),
        staple("lanzhou_lamian", 22.0f, 8.0f, 4.0f, 0.8f, 156f, 42, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 400f)), "Lanzhou beef noodles", "兰州拉面"),
        staple("zhajiangmian", 24.0f, 8.0f, 7.0f, 1.2f, 191f, 48, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 350f)), "Zhajiang noodles", "炸酱面"),
        staple("beef_noodle", 20.0f, 9.0f, 5.0f, 0.8f, 161f, 42, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 400f)), "Beef noodle soup", "牛肉面"),
        staple("yangchun_noodle", 24.0f, 5.0f, 2.0f, 0.6f, 134f, 42, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 300f)), "Plain soup noodles", "阳春面"),
        staple("dandan_noodle", 22.0f, 7.0f, 8.0f, 1.0f, 188f, 50, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 300f)), "Dan dan noodles", "担担面"),
        staple("reganmian", 28.0f, 7.0f, 10.0f, 1.0f, 230f, 55, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 300f)), "Hot dry noodles", "热干面"),
        staple("chongqing_noodle", 22.0f, 7.0f, 6.0f, 0.8f, 170f, 45, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 300f)), "Chongqing noodles", "重庆小面"),
        staple("daoxiao_noodle", 24.0f, 6.0f, 2.0f, 0.8f, 138f, 42, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 350f)), "Knife-cut noodles", "刀削面"),
        staple("luosifen", 22.0f, 6.0f, 5.0f, 1.2f, 157f, 50, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 400f)), "River snail rice noodles", "螺蛳粉"),
        staple("guoqiao_mixian", 20.0f, 7.0f, 5.0f, 0.6f, 153f, 48, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 400f)), "Crossing-bridge noodles", "过桥米线"),
        staple("chao_mifen", 24.0f, 4.0f, 6.0f, 0.5f, 166f, 52, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 300f)), "Fried rice noodles", "炒米粉"),
        staple("chao_niangao", 32.0f, 4.0f, 6.0f, 0.6f, 198f, 70, FoodCategory.GRAIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Fried rice cake", "炒年糕"),
        staple("xiaolongbao", 22.0f, 9.0f, 8.0f, 0.8f, 196f, 50, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 25f)), "Soup dumplings", "小笼包"),
        staple("shaomai", 20.0f, 8.0f, 7.0f, 0.6f, 175f, 52, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 30f)), "Shumai", "烧卖"),
        staple("char_siu_bao", 30.0f, 8.0f, 5.0f, 0.8f, 197f, 55, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.PIECE, 70f)), "BBQ pork bun", "叉烧包"),
        staple("custard_bao", 36.0f, 6.0f, 6.0f, 0.6f, 222f, 62, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 70f)), "Custard bun", "奶黄包"),
        staple("wonton_noodle", 22.0f, 8.0f, 4.0f, 0.6f, 156f, 45, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 350f)), "Wonton noodles", "云吞面"),
        staple("sweet_sour_ribs", 12.0f, 14.0f, 16.0f, 0.2f, 248f, 50, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Sweet and sour ribs", "糖醋排骨"),
        staple("braised_ribs", 5.0f, 16.0f, 18.0f, 0.1f, 246f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Braised pork ribs", "红烧排骨"),
        staple("twice_cooked_pork", 4.0f, 14.0f, 22.0f, 0.4f, 270f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Twice-cooked pork", "回锅肉"),
        staple("yuxiang_pork", 8.0f, 12.0f, 10.0f, 0.8f, 170f, 35, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 180f)), "Fish-fragrant shredded pork", "鱼香肉丝"),
        staple("pepper_pork", 4.0f, 14.0f, 8.0f, 0.8f, 144f, 25, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 180f)), "Pepper shredded pork", "青椒肉丝"),
        staple("jingjiang_pork", 10.0f, 14.0f, 8.0f, 0.6f, 166f, 40, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Peking shredded pork", "京酱肉丝"),
        staple("home_stir_pork", 5.0f, 14.0f, 12.0f, 0.6f, 184f, 25, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 180f)), "Home-style stir-fried pork", "小炒肉"),
        staple("tangcu_liji", 16.0f, 12.0f, 10.0f, 0.3f, 202f, 55, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Sweet and sour pork", "糖醋里脊"),
        staple("cola_chicken_wing", 10.0f, 16.0f, 12.0f, 0.0f, 212f, 45, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.PIECE, 40f)), "Cola chicken wings", "可乐鸡翅"),
        staple("huangmen_chicken", 8.0f, 14.0f, 8.0f, 0.6f, 160f, 35, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Braised chicken", "黄焖鸡"),
        staple("lazi_chicken", 6.0f, 16.0f, 14.0f, 0.8f, 214f, 30, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Chongqing chili chicken", "辣子鸡"),
        staple("saliva_chicken", 4.0f, 18.0f, 10.0f, 0.4f, 178f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Mouthwatering chicken", "口水鸡"),
        staple("baiqie_chicken", 1.0f, 20.0f, 10.0f, 0.0f, 174f, 15, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "White-cut chicken", "白切鸡"),
        staple("salt_baked_chicken", 2.0f, 20.0f, 14.0f, 0.0f, 214f, 15, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Salt-baked chicken", "盐焗鸡"),
        staple("roast_duck", 6.0f, 16.0f, 28.0f, 0.0f, 340f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 100f)), "Roast duck", "烤鸭"),
        staple("char_siu", 10.0f, 16.0f, 12.0f, 0.0f, 212f, 30, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 80f)), "Char siu", "叉烧"),
        staple("boiled_sliced_pork", 4.0f, 14.0f, 14.0f, 0.8f, 198f, 25, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Boiled sliced pork in chili", "水煮肉片"),
        staple("yuxiang_eggplant", 10.0f, 2.0f, 12.0f, 2.0f, 154f, 40, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Fish-fragrant eggplant", "鱼香茄子"),
        staple("disanxian", 14.0f, 2.0f, 10.0f, 1.5f, 154f, 55, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 200f)), "Three fresh vegetables", "地三鲜"),
        staple("suanla_potato", 16.0f, 1.5f, 6.0f, 1.2f, 122f, 60, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Hot and sour potato shreds", "酸辣土豆丝"),
        staple("ganbian_beans", 8.0f, 3.0f, 10.0f, 2.5f, 134f, 30, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Dry-fried green beans", "干煸四季豆"),
        staple("stir_greens", 3.0f, 2.0f, 4.0f, 1.5f, 54f, 15, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Stir-fried greens", "清炒青菜"),
        staple("garlic_broccoli", 5.0f, 3.0f, 5.0f, 2.5f, 73f, 20, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Garlic broccoli", "蒜蓉西兰花"),
        staple("smashed_cucumber", 3.0f, 1.0f, 2.0f, 0.8f, 34f, 15, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Smashed cucumber", "拍黄瓜"),
        staple("poached_shrimp", 1.0f, 18.0f, 1.5f, 0.0f, 90f, 10, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 100f)), "Poached shrimp", "白灼虾"),
        staple("steamed_fish", 1.0f, 18.0f, 4.0f, 0.0f, 112f, 10, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Steamed fish", "清蒸鱼"),
        staple("braised_fish", 4.0f, 16.0f, 8.0f, 0.0f, 152f, 20, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Braised fish", "红烧鱼"),
        staple("tomato_egg_soup", 3.0f, 3.0f, 2.0f, 0.4f, 42f, 30, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Tomato and egg soup", "番茄蛋汤", liquid = true),
        staple("seaweed_egg_soup", 2.0f, 3.0f, 2.0f, 0.3f, 38f, 20, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Seaweed egg-drop soup", "紫菜蛋花汤", liquid = true),
        staple("winter_melon_soup", 2.0f, 0.8f, 1.0f, 0.6f, 20f, 15, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Winter melon soup", "冬瓜汤", liquid = true),
        staple("mala_xiangguo", 8.0f, 10.0f, 14.0f, 1.5f, 198f, 35, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 250f)), "Mala dry pot", "麻辣香锅"),
        staple("huangmen_rice", 22.0f, 10.0f, 8.0f, 0.8f, 200f, 70, FoodCategory.MIXED, listOf(FoodPortion(FoodPortionKind.SERVING, 400f)), "Braised chicken rice", "黄焖鸡米饭"),
        staple("egg_tart", 30.0f, 6.0f, 16.0f, 0.4f, 288f, 65, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 40f)), "Egg tart", "蛋挞"),
        staple("pineapple_bun", 48.0f, 7.0f, 14.0f, 1.0f, 346f, 70, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 80f)), "Pineapple bun", "菠萝包"),
        staple("yolk_pastry", 42.0f, 8.0f, 22.0f, 1.0f, 398f, 60, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 60f)), "Egg yolk pastry", "蛋黄酥"),
        staple("sponge_cupcake", 50.0f, 6.0f, 16.0f, 0.8f, 368f, 70, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 40f)), "Small sponge cake", "小蛋糕"),
        staple("mung_bean_cake", 40.0f, 6.0f, 1.0f, 2.0f, 193f, 50, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 50f)), "Mung bean cake", "绿豆糕"),
        staple("mochi", 45.0f, 3.0f, 4.0f, 0.5f, 228f, 75, FoodCategory.SWEET, listOf(FoodPortion(FoodPortionKind.PIECE, 30f)), "Mochi", "麻薯"),
        staple("guoba", 70.0f, 8.0f, 10.0f, 1.0f, 402f, 80, FoodCategory.SNACK, listOf(FoodPortion(FoodPortionKind.SERVING, 40f)), "Rice crust", "锅巴"),
        staple("bubble_tea", 18.0f, 1.5f, 3.0f, 0.3f, 105f, 65, FoodCategory.BEVERAGE, listOf(FoodPortion(FoodPortionKind.GLASS, 400f)), "Bubble tea", "珍珠奶茶", liquid = true),
        staple("lemon_tea", 8.0f, 0.0f, 0.0f, 0.0f, 32f, 55, FoodCategory.BEVERAGE, listOf(FoodPortion(FoodPortionKind.GLASS, 350f)), "Lemon tea", "柠檬茶", liquid = true),
        staple("latte", 8.0f, 3.0f, 3.0f, 0.0f, 71f, 40, FoodCategory.BEVERAGE, listOf(FoodPortion(FoodPortionKind.GLASS, 240f)), "Caffe latte", "拿铁", liquid = true),
        staple("sour_plum", 10.0f, 0.2f, 0.0f, 0.2f, 41f, 50, FoodCategory.BEVERAGE, listOf(FoodPortion(FoodPortionKind.GLASS, 300f)), "Sour plum drink", "酸梅汤", liquid = true),
        staple("dried_tofu", 5.0f, 16.0f, 8.0f, 1.0f, 156f, 15, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 80f)), "Dried tofu", "香干"),
        staple("fried_tofu", 4.0f, 12.0f, 18.0f, 1.0f, 226f, 15, FoodCategory.PROTEIN, listOf(FoodPortion(FoodPortionKind.SERVING, 80f)), "Fried tofu", "油豆腐"),
        staple("steamed_pumpkin", 10.0f, 1.0f, 0.1f, 0.8f, 45f, 75, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.SERVING, 150f)), "Steamed pumpkin", "蒸南瓜"),
        staple("steamed_taro", 17.0f, 2.0f, 0.2f, 1.0f, 79f, 54, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.SERVING, 120f)), "Steamed taro", "蒸芋头"),
        staple("steamed_yam", 12.0f, 1.9f, 0.2f, 0.8f, 57f, 51, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.SERVING, 120f)), "Steamed Chinese yam", "蒸山药"),
        staple("lotus_root", 7.6f, 1.2f, 0.2f, 1.5f, 37f, 38, FoodCategory.VEGETABLE, listOf(FoodPortion(FoodPortionKind.SERVING, 100f)), "Lotus root", "莲藕"),
        staple("chestnut", 40.0f, 4.0f, 1.5f, 1.2f, 191f, 54, FoodCategory.STARCH, listOf(FoodPortion(FoodPortionKind.SERVING, 50f)), "Chestnut", "板栗")
    )

    private fun staple(
        key: String,
        carbs: Float,
        protein: Float,
        fat: Float,
        fiber: Float,
        kcal: Float,
        gi: Int,
        category: FoodCategory,
        portions: List<FoodPortion>,
        en: String,
        zh: String,
        liquid: Boolean = false
    ) = Staple(key, carbs, protein, fat, fiber, kcal, gi, category, portions, en, zh, liquid)
}
