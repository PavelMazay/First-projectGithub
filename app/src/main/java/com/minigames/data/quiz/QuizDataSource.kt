package com.minigames.data.quiz

import com.minigames.domain.model.QuizQuestion

object QuizDataSource {

    private val allQuestions = listOf(
        QuizQuestion(
            question = "Столица России?",
            options = listOf("Москва", "Санкт-Петербург", "Казань", "Новосибирск"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Сколько планет в Солнечной системе?",
            options = listOf("7", "8", "9", "10"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Химическая формула воды?",
            options = listOf("CO2", "H2O", "O2", "H2O2"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой газ преобладает в атмосфере Земли?",
            options = listOf("Кислород", "Углекислый газ", "Азот", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В каком году человек впервые полетел в космос?",
            options = listOf("1957", "1961", "1969", "1975"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Самая длинная река в мире?",
            options = listOf("Амазонка", "Нил", "Миссисипи", "Янцзы"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько континентов на Земле?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Франции?",
            options = listOf("Лондон", "Берлин", "Париж", "Мадрид"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Войну и мир»?",
            options = listOf("Достоевский", "Толстой", "Чехов", "Пушкин"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько сторон у шестиугольника?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой металл называют «крылатым»?",
            options = listOf("Золото", "Алюминий", "Серебро", "Медь"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Самая большая планета Солнечной системы?",
            options = listOf("Сатурн", "Юпитер", "Нептун", "Уран"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В каком океане находится Марианская впадина?",
            options = listOf("Атлантический", "Индийский", "Тихий", "Северный Ледовитый"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько часов в сутках?",
            options = listOf("12", "24", "48", "36"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой цвет получится при смешивании красного и жёлтого?",
            options = listOf("Зелёный", "Оранжевый", "Фиолетовый", "Коричневый"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Кто изобрёл лампу накаливания?",
            options = listOf("Тесла", "Эдисон", "Фарадей", "Вольта"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Японии?",
            options = listOf("Пекин", "Сеул", "Токио", "Бангкок"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько дней в високосном году?",
            options = listOf("364", "365", "366", "367"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой орган человека отвечает за фильтрацию крови?",
            options = listOf("Сердце", "Печень", "Почки", "Лёгкие"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Эйфелева башня?",
            options = listOf("Италия", "Испания", "Франция", "Германия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько букв в русском алфавите?",
            options = listOf("31", "32", "33", "34"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой газ нужен растениям для фотосинтеза?",
            options = listOf("Кислород", "Азот", "Углекислый газ", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Ромео и Джульетту»?",
            options = listOf("Диккенс", "Шекспир", "Байрон", "Гёте"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Самая высокая гора в мире?",
            options = listOf("К2", "Эверест", "Килиманджаро", "Эльбрус"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько минут в одном часе?",
            options = listOf("30", "60", "90", "100"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Au?",
            options = listOf("Серебро", "Медь", "Золото", "Алюминий"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В каком веке началась Первая мировая война?",
            options = listOf("XIX", "XX", "XXI", "XVIII"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Египта?",
            options = listOf("Александрия", "Каир", "Триполи", "Тунис"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько рёбер у куба?",
            options = listOf("8", "10", "12", "6"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой фрукт называют «королём фруктов» в Юго-Восточной Азии?",
            options = listOf("Банан", "Дуриан", "Манго", "Ананас"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Кто открыл Америку в 1492 году?",
            options = listOf("Магеллан", "Васко да Гама", "Колумб", "Кук"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько материков на Земле?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой язык программирования назван в честь комедийного шоу?",
            options = listOf("Java", "Python", "Ruby", "Swift"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Австралии?",
            options = listOf("Сидней", "Мельбурн", "Канберра", "Брисбен"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько лет длилась Столетняя война?",
            options = listOf("100", "116", "99", "150"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой орган вырабатывает инсулин?",
            options = listOf("Печень", "Почки", "Поджелудочная железа", "Желудок"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране изобрели бумагу?",
            options = listOf("Япония", "Корея", "Китай", "Индия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько градусов в прямом угле?",
            options = listOf("90", "180", "360", "45"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Какой газ выделяют растения при фотосинтезе?",
            options = listOf("Углекислый газ", "Азот", "Кислород", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Преступление и наказание»?",
            options = listOf("Толстой", "Чехов", "Достоевский", "Гоголь"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Самое глубокое озеро в мире?",
            options = listOf("Каспийское", "Байкал", "Танганьика", "Верхнее"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько цветов у радуги?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой металл в жидком состоянии при комнатной температуре?",
            options = listOf("Натрий", "Ртуть", "Галлий", "Цезий"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Бразилии?",
            options = listOf("Рио-де-Жанейро", "Сан-Паулу", "Бразилиа", "Сальвадор"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В каком году пала Берлинская стена?",
            options = listOf("1987", "1989", "1991", "1985"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько костей в теле взрослого человека?",
            options = listOf("186", "206", "226", "246"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Fe?",
            options = listOf("Фтор", "Железо", "Золото", "Франций"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Кто написал «Гамлета»?",
            options = listOf("Диккенс", "Шекспир", "Мольер", "Гёте"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Самый большой океан на Земле?",
            options = listOf("Атлантический", "Индийский", "Тихий", "Северный Ледовитый"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько спутников у Марса?",
            options = listOf("0", "1", "2", "3"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Статуя Свободы?",
            options = listOf("Франция", "Великобритания", "США", "Канада"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой витамин вырабатывается под действием солнца?",
            options = listOf("A", "C", "D", "E"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Германии?",
            options = listOf("Мюнхен", "Гамбург", "Берлин", "Франкфурт"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько лет в одном десятилетии?",
            options = listOf("5", "10", "50", "100"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой прибор измеряет температуру?",
            options = listOf("Барометр", "Термометр", "Гигрометр", "Спидометр"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Кто написал «Евгения Онегина»?",
            options = listOf("Лермонтов", "Грибоедов", "Пушкин", "Гоголь"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько сторон у восьмиугольника?",
            options = listOf("6", "7", "8", "9"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране зародились Олимпийские игры?",
            options = listOf("Рим", "Египет", "Греция", "Китай"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой газ мы выдыхаем?",
            options = listOf("Кислород", "Азот", "Углекислый газ", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Италии?",
            options = listOf("Милан", "Венеция", "Рим", "Неаполь"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько граней у стандартного игрального кубика?",
            options = listOf("4", "6", "8", "12"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Ag?",
            options = listOf("Золото", "Алюминий", "Серебро", "Аргон"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто изобрёл телефон?",
            options = listOf("Эдисон", "Тесла", "Белл", "Маркони"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Самая короткая кость в теле человека?",
            options = listOf("Бедренная", "Стремечко", "Позвонок", "Ключица"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В каком году Юрий Гагарин полетел в космос?",
            options = listOf("1959", "1961", "1963", "1965"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько дней в феврале в невисокосном году?",
            options = listOf("28", "29", "30", "31"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Какой цвет имеет кровь омара в момент поимки?",
            options = listOf("Красный", "Синий", "Бесцветный", "Зелёный"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Канады?",
            options = listOf("Торонто", "Ванкувер", "Оттава", "Монреаль"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Мастера и Маргариту»?",
            options = listOf("Толстой", "Булгаков", "Достоевский", "Пастернак"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько зубов у взрослого человека?",
            options = listOf("28", "30", "32", "34"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Cu?",
            options = listOf("Кобальт", "Кальций", "Медь", "Углерод"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Тадж-Махал?",
            options = listOf("Пакистан", "Бангладеш", "Индия", "Непал"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько планет земной группы в Солнечной системе?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой орган человека самый большой?",
            options = listOf("Печень", "Мозг", "Кожа", "Кишечник"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Испании?",
            options = listOf("Барселона", "Валенсия", "Мадрид", "Севилья"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Три мушкетёра»?",
            options = listOf("Гюго", "Дюма", "Верн", "Золя"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько нулей в миллионе?",
            options = listOf("4", "5", "6", "7"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой газ используют для наполнения воздушных шаров?",
            options = listOf("Кислород", "Водород", "Гелий", "Азот"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В каком году началась Великая Отечественная война?",
            options = listOf("1939", "1940", "1941", "1942"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько камер у сердца человека?",
            options = listOf("2", "3", "4", "5"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Na?",
            options = listOf("Неон", "Натрий", "Никель", "Азот"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Китая?",
            options = listOf("Шанхай", "Гонконг", "Пекин", "Гуанчжоу"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Ревизора»?",
            options = listOf("Пушкин", "Чехов", "Гоголь", "Островский"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько рёбер у октаэдра?",
            options = listOf("8", "10", "12", "14"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой металл использовали алхимики как символ Солнца?",
            options = listOf("Серебро", "Медь", "Золото", "Олово"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Колизей?",
            options = listOf("Греция", "Испания", "Италия", "Турция"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько лет в одном веке?",
            options = listOf("10", "50", "100", "1000"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой орган отвечает за равновесие?",
            options = listOf("Глаза", "Уши", "Нос", "Язык"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Индии?",
            options = listOf("Мумбаи", "Калькутта", "Дели", "Ченнаи"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Горе от ума»?",
            options = listOf("Пушкин", "Грибоедов", "Лермонтов", "Гоголь"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько минут в половине часа?",
            options = listOf("15", "25", "30", "45"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом K?",
            options = listOf("Кальций", "Калий", "Кобальт", "Криптон"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В каком году был основан Рим?",
            options = listOf("753 до н.э.", "500 до н.э.", "1000 до н.э.", "100 до н.э."),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Сколько сторон у пентагона?",
            options = listOf("4", "5", "6", "7"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой газ необходим для горения?",
            options = listOf("Азот", "Углекислый газ", "Кислород", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Аргентины?",
            options = listOf("Кордова", "Росарио", "Буэнос-Айрес", "Мендоса"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Мёртвые души»?",
            options = listOf("Толстой", "Достоевский", "Гоголь", "Тургенев"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько спутников у Земли?",
            options = listOf("0", "1", "2", "3"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом O?",
            options = listOf("Осмий", "Олово", "Кислород", "Золото"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране изобрели компас?",
            options = listOf("Япония", "Китай", "Аравия", "Греция"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько градусов в полном обороте круга?",
            options = listOf("180", "270", "360", "90"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой орган вырабатывает желчь?",
            options = listOf("Желудок", "Почки", "Печень", "Поджелудочная железа"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Южной Кореи?",
            options = listOf("Пусан", "Инчхон", "Сеул", "Тэгу"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Облако в штанах»?",
            options = listOf("Есенин", "Маяковский", "Блок", "Ахматова"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько рёбер у тетраэдра?",
            options = listOf("4", "6", "8", "12"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом C?",
            options = listOf("Кальций", "Хлор", "Углерод", "Кобальт"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится пирамида Хеопса?",
            options = listOf("Судан", "Ливия", "Египет", "Ирак"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько месяцев в году?",
            options = listOf("10", "11", "12", "13"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой газ легче воздуха?",
            options = listOf("Кислород", "Углекислый газ", "Гелий", "Азот"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Турции?",
            options = listOf("Стамбул", "Измир", "Анкара", "Анталья"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Отцы и дети»?",
            options = listOf("Гончаров", "Тургенев", "Толстой", "Достоевский"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько секунд в одной минуте?",
            options = listOf("30", "60", "90", "100"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом N?",
            options = listOf("Неон", "Натрий", "Азот", "Никель"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В каком органе происходит всасывание питательных веществ?",
            options = listOf("Желудок", "Тонкая кишка", "Толстая кишка", "Печень"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Мексики?",
            options = listOf("Гвадалахара", "Монтеррей", "Мехико", "Канкун"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Анну Каренину»?",
            options = listOf("Достоевский", "Толстой", "Чехов", "Тургенев"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько вершин у куба?",
            options = listOf("4", "6", "8", "12"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой газ придаёт голосу «глухой» звук при вдыхании?",
            options = listOf("Кислород", "Гелий", "Сульфур гексафторид", "Азот"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Большой барьерный риф?",
            options = listOf("Индонезия", "Филиппины", "Австралия", "Таиланд"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько дней в неделе?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом H?",
            options = listOf("Гелий", "Гафний", "Водород", "Ртуть"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица ЮАР?",
            options = listOf("Йоханнесбург", "Кейптаун", "Претория", "Дурбан"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Братья Карамазовы»?",
            options = listOf("Толстой", "Чехов", "Достоевский", "Гоголь"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько граней у октаэдра?",
            options = listOf("6", "8", "10", "12"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой металл использовали алхимики как символ Луны?",
            options = listOf("Золото", "Медь", "Серебро", "Олово"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится гора Фудзи?",
            options = listOf("Китай", "Корея", "Япония", "Вьетнам"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько лап у паука?",
            options = listOf("6", "8", "10", "12"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Ca?",
            options = listOf("Углерод", "Калий", "Кальций", "Хлор"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Польши?",
            options = listOf("Краков", "Гданьск", "Варшава", "Вроцлав"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Идиота»?",
            options = listOf("Толстой", "Достоевский", "Тургенев", "Гончаров"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько крыльев у стрекозы?",
            options = listOf("2", "4", "6", "8"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой газ составляет большую часть Солнца?",
            options = listOf("Кислород", "Гелий", "Водород", "Углерод"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Ангкор-Ват?",
            options = listOf("Таиланд", "Вьетнам", "Камбоджа", "Мьянма"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько пальцев на одной руке?",
            options = listOf("4", "5", "6", "7"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом P?",
            options = listOf("Платина", "Свинец", "Фосфор", "Полоний"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Греции?",
            options = listOf("Спарта", "Салоники", "Афины", "Крит"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Двенадцать стульев»?",
            options = listOf("Зощенко", "Ильф и Петров", "Булгаков", "Катаев"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько ног у насекомого?",
            options = listOf("4", "6", "8", "10"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом S?",
            options = listOf("Серебро", "Селен", "Сера", "Стронций"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Стоунхендж?",
            options = listOf("Ирландия", "Шотландия", "Англия", "Уэльс"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько сторон у гексагона?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Cl?",
            options = listOf("Кальций", "Хром", "Хлор", "Кобальт"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Нидерландов?",
            options = listOf("Роттердам", "Гаага", "Амстердам", "Утрехт"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Тихий Дон»?",
            options = listOf("Толстой", "Шолохов", "Фадеев", "Пастернак"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько рёбер у икосаэдра?",
            options = listOf("20", "24", "30", "36"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Mg?",
            options = listOf("Марганец", "Молибден", "Магний", "Медь"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится водопад Виктория?",
            options = listOf("Замбия и Зимбабве", "ЮАР", "Ботсвана", "Намибия"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Сколько граней у додекаэдра?",
            options = listOf("10", "12", "14", "20"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Zn?",
            options = listOf("Цирконий", "Цинк", "Золото", "Цезий"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Швеции?",
            options = listOf("Гётеборг", "Мальмё", "Стокгольм", "Уппсала"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Доктора Живаго»?",
            options = listOf("Шолохов", "Солженицын", "Пастернак", "Ахматова"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько вершин у тетраэдра?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом I?",
            options = listOf("Иридий", "Железо", "Йод", "Индий"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Амальфитанское побережье?",
            options = listOf("Испания", "Греция", "Италия", "Хорватия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько рёбер у додекаэдра?",
            options = listOf("20", "24", "30", "36"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом F?",
            options = listOf("Фосфор", "Фтор", "Железо", "Франций"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Норвегии?",
            options = listOf("Берген", "Тронхейм", "Осло", "Ставангер"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Мы»?",
            options = listOf("Платонов", "Замятин", "Булгаков", "Оруэлл"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько граней у икосаэдра?",
            options = listOf("12", "16", "20", "24"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Pb?",
            options = listOf("Платина", "Палладий", "Свинец", "Полоний"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится озеро Титикака?",
            options = listOf("Колумбия", "Перу и Боливия", "Чили", "Эквадор"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько вершин у октаэдра?",
            options = listOf("6", "8", "10", "12"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Sn?",
            options = listOf("Сера", "Селен", "Олово", "Стронций"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Финляндии?",
            options = listOf("Тампере", "Турку", "Хельсинки", "Оулу"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Собачье сердце»?",
            options = listOf("Зощенко", "Булгаков", "Платонов", "Шолохов"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько вершин у икосаэдра?",
            options = listOf("10", "12", "20", "24"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом He?",
            options = listOf("Гафний", "Ртуть", "Гелий", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Петра?",
            options = listOf("Израиль", "Сирия", "Иордания", "Египет"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько вершин у додекаэдра?",
            options = listOf("10", "12", "20", "24"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Ne?",
            options = listOf("Натрий", "Неон", "Неодим", "Никель"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Португалии?",
            options = listOf("Порту", "Брага", "Лиссабон", "Фару"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Белую гвардию»?",
            options = listOf("Толстой", "Булгаков", "Шолохов", "Пастернак"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько рёбер у икосаэдра?",
            options = listOf("24", "28", "30", "36"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Ar?",
            options = listOf("Серебро", "Аргон", "Золото", "Алюминий"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В какой стране находится Альгамбра?",
            options = listOf("Португалия", "Марокко", "Испания", "Италия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько граней у тетраэдра?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Kr?",
            options = listOf("Калий", "Криптон", "Кобальт", "Кремний"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Австрии?",
            options = listOf("Зальцбург", "Грац", "Вена", "Инсбрук"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Обломова»?",
            options = listOf("Тургенев", "Гончаров", "Достоевский", "Толстой"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько граней у куба?",
            options = listOf("4", "6", "8", "12"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Xe?",
            options = listOf("Иттрий", "Ксенон", "Цинк", "Иридий"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В какой стране находится Нойшванштайн?",
            options = listOf("Австрия", "Швейцария", "Германия", "Чехия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько рёбер у куба?",
            options = listOf("6", "8", "10", "12"),
            correctIndex = 3
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Rn?",
            options = listOf("Рутений", "Радий", "Радон", "Рений"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Швейцарии?",
            options = listOf("Цюрих", "Женева", "Берн", "Базель"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Вишнёвый сад»?",
            options = listOf("Толстой", "Чехов", "Горький", "Бунин"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько сторон у квадрата?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом W?",
            options = listOf("Вольфрам", "Ванадий", "Висмут", "Олово"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "В какой стране находится Замок Дракулы?",
            options = listOf("Болгария", "Сербия", "Румыния", "Венгрия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько углов у треугольника?",
            options = listOf("2", "3", "4", "5"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом U?",
            options = listOf("Уран", "Углерод", "Унбинилий", "Унуноктий"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Столица Чехии?",
            options = listOf("Брно", "Острава", "Прага", "Пльзень"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Чайку»?",
            options = listOf("Толстой", "Горький", "Чехов", "Островский"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько сторон у треугольника?",
            options = listOf("2", "3", "4", "5"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Hg?",
            options = listOf("Гафний", "Гелий", "Ртуть", "Водород"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Замок Нойшванштайн?",
            options = listOf("Австрия", "Швейцария", "Германия", "Лихтенштейн"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько углов у прямоугольника?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Pt?",
            options = listOf("Палладий", "Плутоний", "Платина", "Свинец"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Венгрии?",
            options = listOf("Дебрецен", "Мишкольц", "Будапешт", "Сегед"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Трёх сестёр»?",
            options = listOf("Горький", "Чехов", "Толстой", "Островский"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько сторон у ромба?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Au?",
            options = listOf("Алюминий", "Серебро", "Золото", "Аргон"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Замок Бран?",
            options = listOf("Болгария", "Румыния", "Словакия", "Польша"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько углов у пятиугольника?",
            options = listOf("4", "5", "6", "7"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Al?",
            options = listOf("Аргон", "Актиний", "Алюминий", "Америций"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Румынии?",
            options = listOf("Констанца", "Клуж", "Бухарест", "Тимишоара"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Дядю Ваню»?",
            options = listOf("Толстой", "Чехов", "Горький", "Тургенев"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько сторон у семиугольника?",
            options = listOf("6", "7", "8", "9"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Si?",
            options = listOf("Серебро", "Сера", "Кремний", "Олово"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "В какой стране находится Замок Эдинбурга?",
            options = listOf("Англия", "Уэльс", "Шотландия", "Ирландия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько углов у шестиугольника?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Ti?",
            options = listOf("Таллий", "Титан", "Торий", "Тулий"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Ирландии?",
            options = listOf("Корк", "Голуэй", "Дублин", "Лимерик"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «На дне»?",
            options = listOf("Чехов", "Толстой", "Горький", "Андреев"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько сторон у девятиугольника?",
            options = listOf("8", "9", "10", "11"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Cr?",
            options = listOf("Хлор", "Хром", "Криптон", "Кобальт"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В какой стране находится Замок Лидс?",
            options = listOf("Шотландия", "Уэльс", "Англия", "Ирландия"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько углов у восьмиугольника?",
            options = listOf("6", "7", "8", "9"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Mn?",
            options = listOf("Молибден", "Марганец", "Магний", "Менделевий"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Столица Дании?",
            options = listOf("Ольборг", "Оденсе", "Копенгаген", "Орхус"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Старуху Изергиль»?",
            options = listOf("Чехов", "Толстой", "Горький", "Бунин"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Сколько сторон у десятиугольника?",
            options = listOf("8", "9", "10", "11"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Co?",
            options = listOf("Углерод", "Кобальт", "Медь", "Хром"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "В какой стране находится Замок Шамбор?",
            options = listOf("Бельгия", "Франция", "Испания", "Италия"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Сколько углов у девятиугольника?",
            options = listOf("8", "9", "10", "11"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Какой химический элемент обозначается символом Ni?",
            options = listOf("Натрий", "Неон", "Никель", "Азот"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Столица Бельгии?",
            options = listOf("Антверпен", "Гент", "Брюссель", "Брюгге"),
            correctIndex = 2
        ),
        QuizQuestion(
            question = "Кто написал «Мать»?",
            options = listOf("Толстой", "Горький", "Чехов", "Достоевский"),
            correctIndex = 1
        )
    )

    fun getQuestions(count: Int): List<QuizQuestion> = allQuestions.shuffled().take(count)
}
